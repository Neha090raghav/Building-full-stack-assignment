"use client";
import { Card, CardContent, Typography, CardActions, Button, Box } from "@mui/material";

export default function RoomCard({ room }) {
  // If room is wrapped inside a 'room' property from DTO, unwrap it
  const roomData = room.room || room;

  // Determine room type
  let type = "Unknown";
  if (room.commonType) {
    type = room.commonType.charAt(0) + room.commonType.slice(1).toLowerCase(); // e.g., GYM -> Gym
  } else if (room.ownerName) {
    type = "Apartment";
  }

  return (
    <Card sx={{ height: "100%", display: "flex", flexDirection: "column" }}>
      <CardContent>
        <Typography variant="h6" gutterBottom>
          {roomData.name}
        </Typography>
        <Typography variant="body2" color="text.secondary">
          Type: {type}
        </Typography>
        {room.ownerName && (
          <Typography variant="body2" color="text.secondary">
            Owner: {room.ownerName}
          </Typography>
        )}
        <Box sx={{ mt: 1 }}>
          <Typography variant="body2">Temp: {roomData.currentTemperature}°C</Typography>
          <Typography variant="body2">Heating: {roomData.heatingEnabled ? "ON" : "OFF"}</Typography>
          <Typography variant="body2">Cooling: {roomData.coolingEnabled ? "ON" : "OFF"}</Typography>
        </Box>
      </CardContent>

      <CardActions sx={{ mt: "auto" }}>
        <Button size="small" variant="outlined">
          Details
        </Button>
      </CardActions>
    </Card>
  );
}
