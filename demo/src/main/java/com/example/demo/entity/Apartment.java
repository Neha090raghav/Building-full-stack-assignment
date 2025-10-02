package com.example.demo.entity;



import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "apartments")
public class Apartment {

    @Id
    @GeneratedValue
    private UUID id;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public Building getBuilding() {
        return building;
    }

    public void setBuilding(Building building) {
        this.building = building;
    }

    @Column(nullable = false)
    private String ownerName;

    @OneToOne(optional = false, cascade = CascadeType.ALL)
    @JoinColumn(name = "room_id", unique = true, nullable = false)
    private Room room;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "building_id", nullable = false)
    private Building building;


}

