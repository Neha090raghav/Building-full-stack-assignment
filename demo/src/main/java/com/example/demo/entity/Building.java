package com.example.demo.entity;



import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "buildings")
public class Building {

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getRequestedTemperature() {
        return requestedTemperature;
    }

    public void setRequestedTemperature(double requestedTemperature) {
        this.requestedTemperature = requestedTemperature;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<Apartment> getApartments() {
        return apartments;
    }

    public void setApartments(List<Apartment> apartments) {
        this.apartments = apartments;
    }

    public List<CommonRoom> getCommonRooms() {
        return commonRooms;
    }

    public void setCommonRooms(List<CommonRoom> commonRooms) {
        this.commonRooms = commonRooms;
    }

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private double requestedTemperature = 20.0;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "building", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Apartment> apartments = new ArrayList<>();

    @OneToMany(mappedBy = "building", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CommonRoom> commonRooms = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = createdAt;
        if (requestedTemperature == 0.0) {
            requestedTemperature = 20.0;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }


    public void changeRequestedTemperature(double newTemp) {
        this.requestedTemperature = newTemp;
    }

    public void addApartment(Apartment a) {
        apartments.add(a);
        a.setBuilding(this);
    }

    public void removeApartment(Apartment a) {
        apartments.remove(a);
        a.setBuilding(null);
    }

    public void addCommonRoom(CommonRoom cr) {
        commonRooms.add(cr);
        cr.setBuilding(this);
    }

    public void removeCommonRoom(CommonRoom cr) {
        commonRooms.remove(cr);
        cr.setBuilding(null);
    }


}

