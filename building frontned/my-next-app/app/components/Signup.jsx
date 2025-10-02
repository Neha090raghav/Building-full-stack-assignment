"use client";

import { useState } from "react";
import { Container, TextField, Button, Typography } from "@mui/material";
import axios from "axios";

export default function Signup({ onSignupSuccess }) {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [name, setName] = useState("");
  const [roles, setRoles] = useState("");

  const handleSignup = async () => {
    try {
      await axios.post("http://localhost:8081/auth/signup", {
        username,
        password,
        name,
        roles: roles.split(",").map(r => r.trim())
      });
      alert("Signup successful! You can now login.");
      onSignupSuccess();
    } catch (err) {
      alert("Signup failed: " + err.response?.data?.message || err.message);
    }
  };

  return (
    <div>
      <Typography variant="h5" sx={{ mb: 2 }}>Signup</Typography>
      <TextField label="Name" fullWidth sx={{ mb: 2 }} value={name} onChange={e => setName(e.target.value)} />
      <TextField label="Username" fullWidth sx={{ mb: 2 }} value={username} onChange={e => setUsername(e.target.value)} />
      <TextField label="Password" type="password" fullWidth sx={{ mb: 2 }} value={password} onChange={e => setPassword(e.target.value)} />
      <TextField label="Roles (comma separated)" fullWidth sx={{ mb: 2 }} value={roles} onChange={e => setRoles(e.target.value)} />
      <Button variant="contained" onClick={handleSignup} fullWidth>Signup</Button>
    </div>
  );
}
