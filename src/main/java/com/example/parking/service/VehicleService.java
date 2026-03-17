package com.example.parking.service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.parking.entity.Vehicle;
import com.example.parking.repository.VehicleRepository;   // ✅ IMPORTANT

@Service
public class VehicleService
{
    @Autowired
    private VehicleRepository repo;

    public Vehicle parkVehicle(Vehicle vehicle)
    {
        vehicle.setEntryTime(LocalDateTime.now());
        return repo.save(vehicle);
    }

    public Vehicle exitVehicle(Long id)
    {
        Vehicle v = repo.findById(id).orElseThrow();

        v.setExitTime(LocalDateTime.now());

        long hours = Duration.between(v.getEntryTime(), v.getExitTime()).toHours();

        v.setFee(20 + (hours * 10));

        return repo.save(v);
    }

    // ✅ ADD THIS METHOD
    public List<Vehicle> getAllVehicles()
    {
        return repo.findAll();
    }
}