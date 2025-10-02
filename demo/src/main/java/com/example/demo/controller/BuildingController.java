package com.example.demo.controller;


import com.example.demo.dto.ApartmentDTO;
import com.example.demo.dto.BuildingDTO;
import com.example.demo.dto.CommonRoomDTO;
import com.example.demo.dto.RoomDTO;
import com.example.demo.entity.Building;
import com.example.demo.repository.BuildingRepository;
import com.example.demo.service.BuildingService;
import com.example.demo.service.RoomService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/building")
public class BuildingController {

    private final BuildingService buildingService;
    private final RoomService roomService;

    public BuildingController(BuildingService buildingService, RoomService roomService) {
        this.buildingService = buildingService;
        this.roomService = roomService;
    }

    // Get all buildings
    @GetMapping("/buildings")
    public ResponseEntity<List<BuildingDTO>> getAllBuildings() {
        return ResponseEntity.ok(buildingService.getAllBuildings());
    }

    @PostMapping("/buildings")
    public ResponseEntity<BuildingDTO> createBuilding(@Valid @RequestBody BuildingDTO dto) {
        return ResponseEntity.ok(buildingService.createBuilding(dto));
    }

    @GetMapping("/buildings/{id}")
    public ResponseEntity<BuildingDTO> getBuilding(@PathVariable UUID id) {
        return ResponseEntity.ok(buildingService.getBuilding(id));
    }

    @PutMapping("/buildings/{id}/requested-temp")
    public ResponseEntity<Void> updateRequestedTemp(@PathVariable UUID id,
                                                    @RequestParam double temp) {
        buildingService.updateRequestedTemperature(id, temp);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/buildings/{id}/apartments")
    public ResponseEntity<ApartmentDTO> addApartment(@PathVariable UUID id,
                                                     @Valid @RequestBody ApartmentDTO dto) {
        return ResponseEntity.ok(buildingService.addApartment(id, dto));
    }

    @PostMapping("/buildings/{id}/common-rooms")
    public ResponseEntity<CommonRoomDTO> addCommonRoom(@PathVariable UUID id,
                                                       @Valid @RequestBody CommonRoomDTO dto) {
        return ResponseEntity.ok(buildingService.addCommonRoom(id, dto));
    }



    @GetMapping("/buildings/{id}/rooms/status")
    public ResponseEntity<List<RoomDTO>> getRoomStatuses(@PathVariable UUID id) {
        return ResponseEntity.ok(buildingService.getAllRoomStatuses(id));
    }
}