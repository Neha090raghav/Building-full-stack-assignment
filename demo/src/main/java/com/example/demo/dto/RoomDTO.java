package com.example.demo.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RoomDTO {

    private UUID id;

    @NotBlank(message = "Room name cannot be blank")
    private String name;

    @PositiveOrZero(message = "Current temperature must be zero or positive")
    private double currentTemperature;

    private boolean heatingEnabled;
    private boolean coolingEnabled;

    public RoomDTO() {}

    public RoomDTO(UUID id, String name, double currentTemperature,
                   boolean heatingEnabled, boolean coolingEnabled) {
        this.id = id;
        this.name = name;
        this.currentTemperature = currentTemperature;
        this.heatingEnabled = heatingEnabled;
        this.coolingEnabled = coolingEnabled;
    }

    // Getters & Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getCurrentTemperature() { return currentTemperature; }
    public void setCurrentTemperature(double currentTemperature) { this.currentTemperature = currentTemperature; }

    public boolean isHeatingEnabled() { return heatingEnabled; }
    public void setHeatingEnabled(boolean heatingEnabled) { this.heatingEnabled = heatingEnabled; }

    public boolean isCoolingEnabled() { return coolingEnabled; }
    public void setCoolingEnabled(boolean coolingEnabled) { this.coolingEnabled = coolingEnabled; }


}

