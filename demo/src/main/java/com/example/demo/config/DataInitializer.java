package com.example.demo.config;

import com.example.demo.entity.*;
import com.example.demo.repository.BuildingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component

public class DataInitializer implements CommandLineRunner {

    private final BuildingRepository buildingRepository;

    public DataInitializer(BuildingRepository buildingRepository) {
        this.buildingRepository = buildingRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (buildingRepository.count() == 0) {
            Building building = new Building();
            building.setName("Main Building");
            building.setRequestedTemperature(25.0);


            Apartment apt101 = new Apartment();
            apt101.setOwnerName("Owner 101");
            Room room101 = new Room();
            room101.setName("101");
            room101.setCurrentTemperature(20.0);
            updateRoomStatus(room101, building.getRequestedTemperature());
            apt101.setRoom(room101);
            building.addApartment(apt101);

            Apartment apt102 = new Apartment();
            apt102.setOwnerName("Owner 102");
            Room room102 = new Room();
            room102.setName("102");
            room102.setCurrentTemperature(20.0);
            updateRoomStatus(room102, building.getRequestedTemperature());
            apt102.setRoom(room102);
            building.addApartment(apt102);


            CommonRoom gym = new CommonRoom();
            gym.setCommonType(CommonType.GYM);
            Room gymRoom = new Room();
            gymRoom.setName("Gym");
            gymRoom.setCurrentTemperature(20.0);
            updateRoomStatus(gymRoom, building.getRequestedTemperature());
            gym.setRoom(gymRoom);
            building.addCommonRoom(gym);

            CommonRoom lib = new CommonRoom();
            lib.setCommonType(CommonType.LIBRARY);
            Room libRoom = new Room();
            libRoom.setName("Library");
            libRoom.setCurrentTemperature(20.0);
            updateRoomStatus(libRoom, building.getRequestedTemperature());
            lib.setRoom(libRoom);
            building.addCommonRoom(lib);

            buildingRepository.save(building);
        }
    }

    private void updateRoomStatus(Room r, double requestedTemp) {
        r.setHeatingEnabled(r.getCurrentTemperature() < requestedTemp);
        r.setCoolingEnabled(r.getCurrentTemperature() > requestedTemp);
    }
}

