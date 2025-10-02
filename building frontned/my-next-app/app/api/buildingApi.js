import axios from "axios";
"use client";

const BASE_URL = "http://localhost:8081/api/building";

const getToken = () => localStorage.getItem("token");

const axiosInstance = axios.create({
  baseURL: BASE_URL,
  headers: { Authorization: `Bearer ${getToken()}` },
});

export const fetchBuilding = (id) => axiosInstance.get(`/buildings/${id}`);
export const fetchRoomStatuses = (id) => axiosInstance.get(`/buildings/${id}/rooms/status`);
export const updateRequestedTemp = (id, temp) =>
  axiosInstance.put(`/buildings/${id}/requested-temp`, null, { params: { temp } });
export const addApartment = (id, data) => axiosInstance.post(`/buildings/${id}/apartments`, data);
export const addCommonRoom = (id, data) => axiosInstance.post(`/buildings/${id}/common-rooms`, data);
