package com.example.parking.service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.parking.entity.Vehicle;
import com.example.parking.repository.VehicleRepository;

@Service
public class VehicleService
{
    @Autowired
    private VehicleRepository repo;

    // ENTRY
    public Vehicle parkVehicle(Vehicle vehicle)
{
    vehicle.setEntryTime(LocalDateTime.now());

    List<Integer> available = getAvailableSlots();

    // ✅ check if selected slot is free
    if(!available.contains(vehicle.getSlotNumber()))
    {
        throw new RuntimeException("Slot not available");
    }

    return repo.save(vehicle);
}

    // EXIT (🔥 FIXED FEE LOGIC)
    public Vehicle exitVehicle(Long id)
    {
        Vehicle v = repo.findById(id).orElseThrow();

        v.setExitTime(LocalDateTime.now());

        long hours = Duration.between(v.getEntryTime(), v.getExitTime()).toHours();
        if(hours == 0) hours = 1;

        double base = 0;
        double rate = 0;

        if(v.getVehicleType().equalsIgnoreCase("Car"))
        {
            base = 20;
            rate = 10;
        }
        else if(v.getVehicleType().equalsIgnoreCase("Bike"))
        {
            base = 10;
            rate = 5;
        }
        else if(v.getVehicleType().equalsIgnoreCase("Truck"))
        {
            base = 30;
            rate = 15;
        }

        double fee = base + (hours * rate);

        v.setFee(fee);

        return repo.save(v);
    }

    public List<Vehicle> getAllVehicles()
    {
        return repo.findAll();
    }

    public List<Integer> getAvailableSlots()
    {
        List<Integer> all = List.of(1,2,3,4,5,6,7,8,9,10);

        List<Integer> occupied = repo.findAll()
            .stream()
            .filter(v -> v.getExitTime() == null)
            .map(Vehicle::getSlotNumber)
            .collect(Collectors.toList());

        return all.stream()
            .filter(s -> !occupied.contains(s))
            .collect(Collectors.toList());
    }

    public List<Vehicle> getActiveVehicles()
    {
        return repo.findAll()
            .stream()
            .filter(v -> v.getExitTime() == null)
            .collect(Collectors.toList());
    }

    public int getBestSlot()
    {
        List<Integer> available = getAvailableSlots();

        if(available.isEmpty())
        {
            throw new RuntimeException("Parking Full");
        }

        return available.stream().min(Integer::compare).get();
    }

    public String predictTraffic()
    {
        int active = getActiveVehicles().size();

        if(active >= 8) return "High Traffic 🚨";
        if(active >= 4) return "Medium Traffic ⚠️";
        return "Low Traffic ✅";
    }

    // CLEAR DATA
    public void clearAllVehicles()
    {
        repo.deleteAll();
    }
}