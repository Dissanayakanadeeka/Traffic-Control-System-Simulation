package com.Simulation.service;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.Simulation.model.Intersection;
import com.Simulation.model.LaneDirection;
import com.Simulation.model.Vehicle;
import com.Simulation.model.VehicleType;

@Service
public class TrafficService {

    private final Intersection intersection;
    private long lastSignalChange = System.currentTimeMillis();

    public TrafficService() {
        this.intersection = new Intersection();
    }

    @Scheduled(fixedRate = 1000)
    public void runSimulation() {
        intersection.tick();

        // Change signal every 10 seconds
        if (System.currentTimeMillis() - lastSignalChange > 10000) {
            changeSignal();
        }
    }

    @Scheduled(fixedRate = 3000)
    public void maybeAddVehicle() {
        // Add a vehicle with a 50% chance
        if (ThreadLocalRandom.current().nextBoolean()) {
            LaneDirection direction = ThreadLocalRandom.current().nextBoolean()
                    ? LaneDirection.HORIZONTAL
                    : LaneDirection.VERTICAL;
            addVehicle(VehicleType.random(), direction);
        }
    }

    public Intersection getIntersection() {
        return intersection;
    }

    public void changeSignal() {
        intersection.advanceSignals();
        lastSignalChange = System.currentTimeMillis();
    }

    public void addVehicle(VehicleType type) {
        addVehicle(type, LaneDirection.HORIZONTAL);
    }

    public void addVehicle(VehicleType type, LaneDirection direction) {
        Vehicle newVehicle = new Vehicle(
                UUID.randomUUID().toString(),
                type
        );

        Vehicle lastVehicle = intersection.getLane(direction).getLastVehicle();
        if (lastVehicle != null) {
            newVehicle.setPosition(lastVehicle.getPosition() - Intersection.VEHICLE_SPACING);
        }
        // If no last vehicle, position will be the default -1 from the constructor

        intersection.getLane(direction).addVehicle(newVehicle);
    }
}
