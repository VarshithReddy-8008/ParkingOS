package com.example.parking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;   // ✅ IMPORTANT
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.parking.entity.Vehicle;
import com.example.parking.service.VehicleService;

@RestController
@RequestMapping("/parking")
@CrossOrigin
public class VehicleController
{
    @Autowired
    private VehicleService service;

    @PostMapping("/entry")
    public Vehicle entry(@RequestBody Vehicle v)
    {
        return service.parkVehicle(v);
    }

    @PutMapping("/exit/{id}")
    public Vehicle exit(@PathVariable Long id)
    {
        return service.exitVehicle(id);
    }

    // ✅ ADD THIS METHOD
    @GetMapping("/all")
    public List<Vehicle> getAllVehicles()
    {
        return service.getAllVehicles();
    }
}