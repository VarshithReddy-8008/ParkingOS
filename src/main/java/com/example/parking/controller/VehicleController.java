package com.example.parking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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

    @GetMapping("/all")
    public List<Vehicle> getAll()
    {
        return service.getAllVehicles();
    }

    @GetMapping("/available-slots")
    public List<Integer> getSlots()
    {
        return service.getAvailableSlots();
    }

    @GetMapping("/active")
    public List<Vehicle> getActive()
    {
        return service.getActiveVehicles();
    }

    @GetMapping("/best-slot")
    public int bestSlot()
    {
        return service.getBestSlot();
    }

    @GetMapping("/predict")
    public String predict()
    {
        return service.predictTraffic();
    }

    // 🗑 NEW API
    @DeleteMapping("/clear")
    public String clearAll()
    {
        service.clearAllVehicles();
        return "All records cleared";
    }
}