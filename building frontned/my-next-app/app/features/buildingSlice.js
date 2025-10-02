// features/buildingSlice.js
import { createSlice, createAsyncThunk } from "@reduxjs/toolkit";
import axios from "axios";

const BASE_URL = "http://localhost:8081/api/building";

const createAxiosInstance = () => {
  const token = localStorage.getItem("token");
  return axios.create({
    baseURL: BASE_URL,
    headers: { Authorization: `Bearer ${token}` },
  });
};

// -------------------- THUNKS --------------------

// Get all buildings
export const getAllBuildings = createAsyncThunk(
  "building/getAllBuildings",
  async (_, { rejectWithValue }) => {
    try {
      const axiosInstance = createAxiosInstance();
      const res = await axiosInstance.get("/buildings");
      return res.data;
    } catch (err) {
      return rejectWithValue(err.response?.data || err.message);
    }
  }
);


export const getBuilding = createAsyncThunk(
  "building/getBuilding",
  async (buildingId, { rejectWithValue }) => {
    try {
      const axiosInstance = createAxiosInstance();
      const res = await axiosInstance.get(`/buildings/${buildingId}`);
      return res.data;
    } catch (err) {
      return rejectWithValue(err.response?.data || err.message);
    }
  }
);

// Update requested temperature
export const updateRequestedTemp = createAsyncThunk(
  "building/updateRequestedTemp",
  async ({ buildingId, temp }, { rejectWithValue }) => {
    try {
      const axiosInstance = createAxiosInstance();
      await axiosInstance.put(`/buildings/${buildingId}/requested-temp`, null, { params: { temp } });
      return temp;
    } catch (err) {
      return rejectWithValue(err.response?.data || err.message);
    }
  }
);

// Add apartment
export const addApartment = createAsyncThunk(
  "building/addApartment",
  async ({ buildingId, apartmentData }, { rejectWithValue }) => {
    try {
      const axiosInstance = createAxiosInstance();
      console.log("in service",apartmentData);
      const res = await axiosInstance.post(`/buildings/${buildingId}/apartments`, apartmentData);
      return res.data;
    } catch (err) {
      return rejectWithValue(err.response?.data || err.message);
    }
  }
);

// Add common room
export const addCommonRoom = createAsyncThunk(
  "building/addCommonRoom",
  async ({ buildingId, commonRoomData }, { rejectWithValue }) => {
    try {
      const axiosInstance = createAxiosInstance();
      const res = await axiosInstance.post(`/buildings/${buildingId}/common-rooms`, commonRoomData);
      return res.data;
    } catch (err) {
      return rejectWithValue(err.response?.data || err.message);
    }
  }
);

// Get room statuses
export const getRoomStatuses = createAsyncThunk(
  "building/getRoomStatuses",
  async (buildingId, { rejectWithValue }) => {
    try {
      const axiosInstance = createAxiosInstance();
      const res = await axiosInstance.get(`/buildings/${buildingId}/rooms/status`);
      return res.data;
    } catch (err) {
      return rejectWithValue(err.response?.data || err.message);
    }
  }
);

// -------------------- SLICE --------------------
const buildingSlice = createSlice({
  name: "building",
  initialState: {
    buildings: [],
    building: null,
    buildingId: null,
    rooms: [],
    status: "idle",
    error: null,
  },
  reducers: {
    clearBuildingState: (state) => {
      state.building = null;
      state.buildingId = null;
      state.rooms = [];
      state.status = "idle";
      state.error = null;
    },
  },
  extraReducers: (builder) => {
    builder
      // getAllBuildings
      .addCase(getAllBuildings.pending, (state) => { state.status = "loading"; })
      .addCase(getAllBuildings.fulfilled, (state, action) => {
        state.status = "succeeded";
        state.buildings = action.payload;
      })
      .addCase(getAllBuildings.rejected, (state, action) => {
        state.status = "failed";
        state.error = action.payload;
      })
      // getBuilding
      .addCase(getBuilding.pending, (state) => { state.status = "loading"; })
      .addCase(getBuilding.fulfilled, (state, action) => {
        state.status = "succeeded";
        state.building = action.payload;
        state.buildingId = action.payload.id;
      })
      .addCase(getBuilding.rejected, (state, action) => {
        state.status = "failed";
        state.error = action.payload;
      })
      // updateRequestedTemp
      .addCase(updateRequestedTemp.pending, (state) => { state.status = "loading"; })
      .addCase(updateRequestedTemp.fulfilled, (state, action) => {
        state.status = "succeeded";
        if (state.building) state.building.requestedTemperature = action.payload;
      })
      .addCase(updateRequestedTemp.rejected, (state, action) => {
        state.status = "failed";
        state.error = action.payload;
      })
      // addApartment
      .addCase(addApartment.fulfilled, (state, action) => {
        state.building?.apartments.push(action.payload);
      })
      // addCommonRoom
      .addCase(addCommonRoom.fulfilled, (state, action) => {
        state.building?.commonRooms.push(action.payload);
      })
      // getRoomStatuses
      .addCase(getRoomStatuses.fulfilled, (state, action) => {
        state.rooms = action.payload;
      });
  },
});
export const { clearBuildingState } = buildingSlice.actions;
export default buildingSlice.reducer;
