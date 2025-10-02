package com.example.demo.service;



import com.example.demo.dto.ApartmentDTO;
import com.example.demo.dto.BuildingDTO;
import com.example.demo.dto.CommonRoomDTO;
import com.example.demo.dto.RoomDTO;
import com.example.demo.entity.*;
import com.example.demo.exception.NotFoundException;
import com.example.demo.repository.ApartmentRepository;
import com.example.demo.repository.BuildingRepository;
import com.example.demo.repository.CommonRoomRepository;
import com.example.demo.repository.RoomRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Transactional
public class BuildingService {

    private final BuildingRepository buildingRepository;
    private final ApartmentRepository apartmentRepository;
    private final CommonRoomRepository commonRoomRepository;
    private final RoomRepository roomRepository;

    public BuildingService(BuildingRepository buildingRepository, ApartmentRepository apartmentRepository, CommonRoomRepository commonRoomRepository, RoomRepository roomRepository) {
        this.buildingRepository = buildingRepository;
        this.apartmentRepository = apartmentRepository;
        this.commonRoomRepository = commonRoomRepository;
        this.roomRepository = roomRepository;
    }

    public BuildingDTO createBuilding(BuildingDTO dto) {
        Building building = new Building();
        building.setName(dto.getName());
        building.setRequestedTemperature(dto.getRequestedTemperature() > 0 ? dto.getRequestedTemperature() : 20.0);

        dto.getApartments().forEach(aDto -> {
            Apartment a = new Apartment();
            a.setOwnerName(aDto.getOwnerName());
            Room r = new Room();
            r.setName(aDto.getRoom().getName());
            r.setCurrentTemperature(aDto.getRoom().getCurrentTemperature());
            updateRoomStatus(r, building.getRequestedTemperature());
            a.setRoom(r);
            building.addApartment(a);
        });

        dto.getCommonRooms().forEach(cDto -> {
            CommonRoom cr = new CommonRoom();
            cr.setCommonType(CommonType.valueOf(cDto.getCommonType()));
            Room r = new Room();
            r.setName(cDto.getRoom().getName());
            r.setCurrentTemperature(cDto.getRoom().getCurrentTemperature());
            updateRoomStatus(r, building.getRequestedTemperature());
            cr.setRoom(r);
            building.addCommonRoom(cr);
        });

        buildingRepository.save(building);
        return mapToDTO(building);
    }
    public List<BuildingDTO> getAllBuildings() {
        return buildingRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    public BuildingDTO getBuilding(UUID id) {
        Building b = buildingRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Building not found with id: " + id));
        return mapToDTO(b);
    }

    public void updateRequestedTemperature(UUID id, double temp) {
        Building b = buildingRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Building not found with id: " + id));
        b.setRequestedTemperature(temp);

        b.getApartments().forEach(a -> updateRoomStatus(a.getRoom(), temp));
        b.getCommonRooms().forEach(c -> updateRoomStatus(c.getRoom(), temp));

        buildingRepository.save(b);
    }

    public ApartmentDTO addApartment(UUID buildingId, ApartmentDTO dto) {
        Building b = buildingRepository.findById(buildingId)
                .orElseThrow(() -> new NotFoundException("Building not found with id: " + buildingId));

        Apartment a = new Apartment();
        a.setOwnerName(dto.getOwnerName());
        Room r = new Room();
        r.setName(dto.getRoom().getName());
        r.setCurrentTemperature(dto.getRoom().getCurrentTemperature());
        updateRoomStatus(r, b.getRequestedTemperature());
        a.setRoom(r);
        b.addApartment(a);

        Building savedBuilding = buildingRepository.save(b);


        Apartment savedCr = savedBuilding.getApartments()
                .stream()
                .filter(c -> c.getRoom().getName().equals(r.getName()))
                .findFirst()
                .orElseThrow();

        return mapToDTO(savedCr);
    }

    public CommonRoomDTO addCommonRoom(UUID buildingId, CommonRoomDTO dto) {
        Building b = buildingRepository.findById(buildingId)
                .orElseThrow(() -> new NotFoundException("Building not found with id: " + buildingId));

        CommonRoom cr = new CommonRoom();
        cr.setCommonType(CommonType.valueOf(dto.getCommonType()));
        Room r = new Room();
        r.setName(dto.getRoom().getName());
        r.setCurrentTemperature(dto.getRoom().getCurrentTemperature());
        updateRoomStatus(r, b.getRequestedTemperature());
        cr.setRoom(r);

        b.addCommonRoom(cr);
        Building savedBuilding = buildingRepository.save(b);


        CommonRoom savedCr = savedBuilding.getCommonRooms()
                .stream()
                .filter(c -> c.getRoom().getName().equals(r.getName()))
                .findFirst()
                .orElseThrow();

        return mapToDTO(savedCr);
    }

    public List<RoomDTO> getAllRoomStatuses(UUID buildingId) {
        Building b = buildingRepository.findById(buildingId)
                .orElseThrow(() -> new NotFoundException("Building not found with id: " + buildingId));
        List<RoomDTO> rooms = new ArrayList<>();
        b.getApartments().forEach(a -> rooms.add(mapToDTO(a.getRoom())));
        b.getCommonRooms().forEach(c -> rooms.add(mapToDTO(c.getRoom())));
        return rooms;
    }


    private void updateRoomStatus(Room r, double requestedTemp) {
        r.setHeatingEnabled(r.getCurrentTemperature() < requestedTemp);
        r.setCoolingEnabled(r.getCurrentTemperature() > requestedTemp);
    }


    private BuildingDTO mapToDTO(Building b) {
        List<ApartmentDTO> apartments = b.getApartments().stream()
                .map(a -> new ApartmentDTO(a.getId(), a.getOwnerName(), mapToDTO(a.getRoom())))
                .toList();
        List<CommonRoomDTO> commons = b.getCommonRooms().stream()
                .map(c -> new CommonRoomDTO(c.getId(), c.getCommonType().name(), mapToDTO(c.getRoom())))
                .toList();
        return new BuildingDTO(b.getId(), b.getName(), b.getRequestedTemperature(), apartments, commons);
    }

    private ApartmentDTO mapToDTO(Apartment a) {
        return new ApartmentDTO(a.getId(), a.getOwnerName(), mapToDTO(a.getRoom()));
    }

    private CommonRoomDTO mapToDTO(CommonRoom c) {
        return new CommonRoomDTO(c.getId(), c.getCommonType().name(), mapToDTO(c.getRoom()));
    }

    private RoomDTO mapToDTO(Room r) {
        return new RoomDTO(r.getId(), r.getName(), r.getCurrentTemperature(), r.isHeatingEnabled(), r.isCoolingEnabled());
    }
}