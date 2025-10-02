import { configureStore } from "@reduxjs/toolkit";
import buildingReducer from "../app/features/buildingSlice";
import authReducer from "../app/features/authSlice";

export const store = configureStore({
  reducer: {
    building: buildingReducer,
    auth: authReducer,
  },
});

export default store;
