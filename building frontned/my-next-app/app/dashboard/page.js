"use client";
import { useEffect, useState } from "react";
import { useSelector, useDispatch } from "react-redux";
import { useRouter } from "next/navigation";
import {
  getAllBuildings,
  getBuilding,
  getRoomStatuses,
  updateRequestedTemp,
  addApartment,
  addCommonRoom,
} from "../features/buildingSlice";
import BuildingCard from "../components/BuildingCard";
import RoomCard from "../components/RoomCard";
import RoomForm from "../components/RoomForm";
import {
  Container,
  Typography,
  CircularProgress,
  Grid,
  Button,
  Dialog,
  DialogTitle,
  DialogContent,
  Box,
} from "@mui/material";

export default function Dashboard() {
  const dispatch = useDispatch();
  const router = useRouter();

  const { buildings, building, rooms, status, error } = useSelector(
    (state) => state.building
  );

  const [selectedBuildingId, setSelectedBuildingId] = useState(null);
  const [newTemp, setNewTemp] = useState(20);
  const [openRoomDialog, setOpenRoomDialog] = useState(false);
  const [roomType, setRoomType] = useState("apartment");

  // Route protection
  useEffect(() => {
    const token = localStorage.getItem("token");
    if (!token) router.push("/");
  }, [router]);

  // Fetch all buildings
  useEffect(() => {
    dispatch(getAllBuildings());
  }, [dispatch]);

  // Fetch selected building details
  useEffect(() => {
    if (!selectedBuildingId) return;

    async function fetchBuildingData() {
      await dispatch(getBuilding(selectedBuildingId));
      await dispatch(getRoomStatuses(selectedBuildingId));
    }
    fetchBuildingData();
  }, [selectedBuildingId, dispatch]);

  const handleTempChange = () => {
    if (selectedBuildingId) {
      dispatch(
        updateRequestedTemp({ buildingId: selectedBuildingId, temp: newTemp })
      );
    }
  };

  const handleAddRoom = (type, data) => {
    if (!selectedBuildingId) return;

    const payload =
      type === "apartment"
        ? { ownerName: data.ownerName, room: structuredClone(data.room) }
        : { commonType: data.commonType, room: structuredClone(data.room) };

    if (type === "apartment") {
      dispatch(
        addApartment({ buildingId: selectedBuildingId, apartmentData: payload })
      );
    } else {
      dispatch(
        addCommonRoom({
          buildingId: selectedBuildingId,
          commonRoomData: payload,
        })
      );
      dispatch(getBuilding(selectedBuildingId));
      dispatch(getRoomStatuses(selectedBuildingId));
    }
  };

  const handleOpenDialog = (type) => {
    setRoomType(type);
    setOpenRoomDialog(true);
  };

  const handleCloseDialog = () => setOpenRoomDialog(false);

  if (status === "loading")
    return <CircularProgress sx={{ mt: 5, display: "block", mx: "auto" }} />;
  if (error) return <Typography color="error">{JSON.stringify(error)}</Typography>;

  return (
    <Box
      sx={{
        minHeight: "100vh",
        py: 5,
        px: 2,
        background: "linear-gradient(to right, #e0f7fa, #80deea, #26c6da)",
      }}
    >
      <Container>
        <Typography variant="h4" sx={{ mb: 3, color: "#004d40" }}>
          Buildings
        </Typography>

        {/* Buildings Grid */}
        <Grid container spacing={3}>
          {buildings?.map((b) => (
            <Grid item xs={12} sm={6} md={4} key={b.id}>
              <BuildingCard
                building={b}
                onClick={() => {
                  setSelectedBuildingId(b.id);
                  setNewTemp(b.requestedTemperature || 20);
                }}
                isSelected={selectedBuildingId === b.id}
                newTemp={selectedBuildingId === b.id ? newTemp : 20}
                setNewTemp={setNewTemp}
                onChangeTemp={handleTempChange}
                onBack={() => setSelectedBuildingId(null)}
              />
            </Grid>
          ))}
        </Grid>

        {/* Rooms Section */}
        {building && selectedBuildingId &&(
          <>
            <Typography
              variant="h5"
              sx={{ mt: 5, mb: 2, color: "#004d40" }}
            >
              Rooms
            </Typography>

            <Grid container spacing={3}>
              {rooms.map((room) => (
                <Grid item xs={12} sm={6} md={3} key={room.id || room.room?.name}>
                  <RoomCard room={room} />
                </Grid>
              ))}
            </Grid>

            {/* Add Room Buttons */}
            <Box sx={{ mt: 3 }}>
              <Button
                variant="contained"
                sx={{ mr: 2 }}
                onClick={() => handleOpenDialog("apartment")}
              >
                Add Apartment
              </Button>
              <Button variant="contained" onClick={() => handleOpenDialog("common")}>
                Add Common Room
              </Button>
            </Box>

            {/* Add Room Modal */}
            <Dialog
              open={openRoomDialog}
              onClose={handleCloseDialog}
              maxWidth="sm"
              fullWidth
            >
              <DialogTitle>
                {roomType === "apartment" ? "Add Apartment" : "Add Common Room"}
              </DialogTitle>
              <DialogContent>
                <RoomForm
                  type={roomType}
                  onSubmit={(data) => {
                    handleAddRoom(roomType, data);
                    handleCloseDialog();
                  }}
                />
              </DialogContent>
            </Dialog>
          </>
        )}
      </Container>
    </Box>
  );
}
