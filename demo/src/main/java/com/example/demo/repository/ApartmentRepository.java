package com.example.demo.repository;

import com.example.demo.entity.Apartment;
import com.example.demo.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ApartmentRepository extends JpaRepository<Apartment, UUID> {}
