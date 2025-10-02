"use client";
import { Card, CardContent, Typography, Button, Box, TextField } from "@mui/material";

export default function BuildingCard({
  building,
  isSelected,
  newTemp,
  setNewTemp,
  onChangeTemp,
  onClick,
  onBack, // function to deselect the building
}) {
  return (
    <Card sx={{ cursor: "pointer", height: "100%" }}>
      <CardContent>
        <Typography variant="h6">{building.name}</Typography>
        {building.address && (
          <Typography variant="body2" color="text.secondary">
            {building.address}
          </Typography>
        )}
        <Typography variant="body2" sx={{ mt: 1 }}>
          Apartments: {building.apartments?.length || 0} | Common Rooms: {building.commonRooms?.length || 0}
        </Typography>

        {/* Temperature input shown only if this building is selected */}
        {isSelected && (
          <Box sx={{ mt: 2, display: "flex", alignItems: "center", gap: 1 }}>
            <TextField
              type="number"
              label="Requested Temp"
              value={newTemp}
              onChange={(e) => setNewTemp(Number(e.target.value))}
              size="small"
            />
            <Button variant="contained" size="small" onClick={onChangeTemp}>
              Set Temp
            </Button>
          </Box>
        )}
      </CardContent>

      <Box sx={{ display: "flex", justifyContent: "flex-end", p: 1 }}>
        {isSelected ? (
          <Button size="small" variant="outlined" onClick={onBack}>
            Back
          </Button>
        ) : (
          <Button size="small" onClick={onClick}>
            View Details
          </Button>
        )}
      </Box>
    </Card>
  );
}
