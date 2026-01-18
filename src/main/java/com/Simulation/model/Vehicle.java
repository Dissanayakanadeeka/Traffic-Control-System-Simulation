package com.Simulation.model;

public class Vehicle {

    private String id;
    private VehicleType type;
    private int position;

    public Vehicle(String id, VehicleType type) {
        this.id = id;
        this.type = type;
        this.position = -3; // Start off-screen
    }

    public String getId() {
        return id;
    }

    public VehicleType getType() {
        return type;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

}
