package com.example.demo.dto;



import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.List;
import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BuildingDTO {

    private UUID id;

    @NotBlank(message = "Building name cannot be blank")
    private String name;

    @PositiveOrZero(message = "Requested temperature must be zero or positive")
    private double requestedTemperature;

    @NotNull
    private List<ApartmentDTO> apartments;

    @NotNull
    private List<CommonRoomDTO> commonRooms;

    public BuildingDTO() {}

    public BuildingDTO(UUID id, String name, double requestedTemperature,
                       List<ApartmentDTO> apartments, List<CommonRoomDTO> commonRooms) {
        this.id = id;
        this.name = name;
        this.requestedTemperature = requestedTemperature;
        this.apartments = apartments;
        this.commonRooms = commonRooms;
    }

    // Getters & Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getRequestedTemperature() { return requestedTemperature; }
    public void setRequestedTemperature(double requestedTemperature) { this.requestedTemperature = requestedTemperature; }

    public List<ApartmentDTO> getApartments() { return apartments; }
    public void setApartments(List<ApartmentDTO> apartments) { this.apartments = apartments; }

    public List<CommonRoomDTO> getCommonRooms() { return commonRooms; }
    public void setCommonRooms(List<CommonRoomDTO> commonRooms) { this.commonRooms = commonRooms; }
}

