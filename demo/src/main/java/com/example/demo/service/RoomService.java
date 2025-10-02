package com.example.demo.service;

import com.example.demo.dto.RoomDTO;
import com.example.demo.entity.Building;
import com.example.demo.entity.Room;
import com.example.demo.repository.BuildingRepository;
import com.example.demo.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service

public class RoomService {

    private final RoomRepository roomRepository;
    private final BuildingRepository buildingRepository;

    public RoomService(RoomRepository roomRepository, BuildingRepository buildingRepository) {
        this.roomRepository = roomRepository;
        this.buildingRepository = buildingRepository;
    }

    public RoomDTO addRoom(RoomDTO dto) {
        Room r = new Room();
        r.setName(dto.getName());
        r.setCurrentTemperature(dto.getCurrentTemperature());
        // heating/cooling must be set after parent building is assigned
        roomRepository.save(r);
        return mapToDTO(r);
    }

    public RoomDTO editRoom(UUID id, RoomDTO dto) {
        Room r = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        r.setName(dto.getName());
        r.setCurrentTemperature(dto.getCurrentTemperature());

        // recalc heating/cooling if parent building exists
        Building b = r.getApartment() != null ? r.getApartment().getBuilding() : r.getCommonRoom().getBuilding();
        if (b != null) {
            r.setHeatingEnabled(r.getCurrentTemperature() < b.getRequestedTemperature());
            r.setCoolingEnabled(r.getCurrentTemperature() > b.getRequestedTemperature());
        }

        roomRepository.save(r);
        return mapToDTO(r);
    }

    public void deleteRoom(UUID id) {
        Room r = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        roomRepository.delete(r);
    }

    public RoomDTO getRoom(UUID id) {
        Room r = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        return mapToDTO(r);
    }

    private RoomDTO mapToDTO(Room r) {
        return new RoomDTO(r.getId(), r.getName(), r.getCurrentTemperature(), r.isHeatingEnabled(), r.isCoolingEnabled());
    }
}

