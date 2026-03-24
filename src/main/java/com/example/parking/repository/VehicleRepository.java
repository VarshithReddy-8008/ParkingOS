package com.example.parking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.parking.entity.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long>
{
}