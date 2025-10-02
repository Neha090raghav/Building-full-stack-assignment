"use client";
import { useState } from "react";
import { TextField, Button, Box, FormControlLabel, Switch, MenuItem, Select } from "@mui/material";

export default function RoomForm({ type, onSubmit }) {
  const [name, setName] = useState("");
  const [owner, setOwner] = useState("");
  const [currentTemperature, setCurrentTemperature] = useState(20);
  const [coolingEnabled, setCoolingEnabled] = useState(false);
  const [heatingEnabled, setHeatingEnabled] = useState(false);
  const [tolerance, setTolerance] = useState(2);
  const [commonType, setCommonType] = useState("LAUNDRY");

  const handleSubmit = () => {
    const roomPayload = {
      name,
      currentTemperature,
      coolingEnabled,
      heatingEnabled,
      tolerance,
    };

    if (type === "apartment") onSubmit({ ownerName: owner, room: roomPayload });
    else onSubmit({ commonType, room: roomPayload });

    setName("");
    setOwner("");
    setCurrentTemperature(20);
    setCoolingEnabled(false);
    setHeatingEnabled(false);
    setTolerance(2);
    setCommonType("LAUNDRY");
  };

  return (
    <Box sx={{ display: "flex", flexDirection: "column", gap: 2, mb: 3 }}>
      <TextField label="Room Name" value={name} onChange={(e) => setName(e.target.value)} />

      {type === "apartment" && <TextField label="Owner Name" value={owner} onChange={(e) => setOwner(e.target.value)} />}

      {type === "common" && (
        <Select value={commonType} onChange={(e) => setCommonType(e.target.value)}>
          <MenuItem value="LAUNDRY">Laundry</MenuItem>
          <MenuItem value="CONFERENCE">Library</MenuItem>
          <MenuItem value="GYM">Gym</MenuItem>
        </Select>
      )}

      <TextField
        label="Current Temperature"
        type="number"
        value={currentTemperature}
        onChange={(e) => setCurrentTemperature(Number(e.target.value))}
      />
      <TextField label="Tolerance" type="number" value={tolerance} onChange={(e) => setTolerance(Number(e.target.value))} />

      <FormControlLabel
        control={<Switch checked={coolingEnabled} onChange={(e) => setCoolingEnabled(e.target.checked)} />}
        label="Cooling Enabled"
      />
      <FormControlLabel
        control={<Switch checked={heatingEnabled} onChange={(e) => setHeatingEnabled(e.target.checked)} />}
        label="Heating Enabled"
      />

      <Button variant="contained" onClick={handleSubmit}>
        Add {type === "apartment" ? "Apartment" : "Common Room"}
      </Button>
    </Box>
  );
}
