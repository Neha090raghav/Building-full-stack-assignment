"use client"; // this is now a true client component

import { Provider } from "react-redux";
import { store } from "../store";
import CssBaseline from "@mui/material/CssBaseline";

export default function Providers({ children }) {
  return (
    <Provider store={store}>
      <CssBaseline />
      {children}
    </Provider>
  );
}
