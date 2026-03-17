package com.example.parking.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Vehicle
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String vehicleNumber;
    private String vehicleType;
    private int slotNumber;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double fee;

    public Vehicle()
    {
    }

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public String getVehicleNumber()
    {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber)
    {
        this.vehicleNumber = vehicleNumber;
    }

    public String getVehicleType()
    {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType)
    {
        this.vehicleType = vehicleType;
    }

    public int getSlotNumber()
    {
        return slotNumber;
    }

    public void setSlotNumber(int slotNumber)
    {
        this.slotNumber = slotNumber;
    }

    public LocalDateTime getEntryTime()
    {
        return entryTime;
    }

    public void setEntryTime(LocalDateTime entryTime)
    {
        this.entryTime = entryTime;
    }

    public LocalDateTime getExitTime()
    {
        return exitTime;
    }

    public void setExitTime(LocalDateTime exitTime)
    {
        this.exitTime = exitTime;
    }

    public double getFee()
    {
        return fee;
    }

    public void setFee(double fee)
    {
        this.fee = fee;
    }
}