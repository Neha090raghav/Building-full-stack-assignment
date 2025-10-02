"use client";

import { useState } from "react";
import { useRouter } from "next/navigation";
import { Container, TextField, Button, Typography } from "@mui/material";
import axios from "axios";
import Signup from "./components/Signup";

import styles from "./styles/Auth.module.css";

export default function AuthPage() {
  const [showLogin, setShowLogin] = useState(true);
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const router = useRouter();

  const handleLogin = async () => {
    try {
      const res = await axios.post("http://localhost:8081/auth/login", { username, password });
      localStorage.setItem("token", res.data.jwt);
      router.push("/dashboard");
    } catch (err) {
      alert("Login failed: " + err.response?.data?.message || err.message);
    }
  };

  return (
    <div className={styles.container}>
      <div className={styles.formBox}>
        {showLogin ? (
          <div>
            <Typography variant="h4" sx={{ mb: 3 }}>Login</Typography>
            <TextField
  label="Username"
  value={username}
  onChange={(e) => setUsername(e.target.value)}
  fullWidth
  sx={{ mb: 2 }}
/>
<TextField
  label="Password"
  type="password"
  value={password}
  onChange={(e) => setPassword(e.target.value)}
  fullWidth
  sx={{ mb: 2 }}
/>
            <Button variant="contained" onClick={handleLogin} fullWidth>Login</Button>
          </div>
        ) : (
          <Signup onSignupSuccess={() => setShowLogin(true)} />
        )}
        <div className={styles.buttonGroup}>
          <button className={styles.toggleButton} onClick={() => setShowLogin(true)}>Login</button>
          <button className={styles.toggleButton} onClick={() => setShowLogin(false)}>Signup</button>
        </div>
      </div>
    </div>
  );
}
