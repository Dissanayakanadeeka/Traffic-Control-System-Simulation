package com.Simulation.model;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.stream.Collectors;

public class Lane {

    private Queue<Vehicle> vehicles;

    public Lane() {
        this.vehicles = new LinkedList<>();
    }

    public void addVehicle(Vehicle vehicle) {
        // Assume vehicle position is already set, or default to -1 (off-screen)
        vehicles.add(vehicle);
    }

    public void clearVehicles() {
        vehicles.clear();
    }

    public int getVehicleCount() {
        return vehicles.size();
    }

    public Vehicle getLastVehicle() {
        if (vehicles instanceof LinkedList && !vehicles.isEmpty()) {
            return ((LinkedList<Vehicle>) vehicles).getLast();
        }
        return null;
    }

    public List<Vehicle> getVehicles() {
        return new LinkedList<>(vehicles); // Return a copy for iteration
    }
}
