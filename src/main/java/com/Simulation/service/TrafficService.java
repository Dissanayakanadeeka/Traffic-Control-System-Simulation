package com.Simulation.service;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.Simulation.model.Intersection;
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
            addVehicle(VehicleType.random());
        }
    }

    public Intersection getIntersection() {
        return intersection;
    }

    public void changeSignal() {
        intersection.getTrafficLight().changeState();
        lastSignalChange = System.currentTimeMillis();
    }

    public void addVehicle(VehicleType type) {
        Vehicle newVehicle = new Vehicle(
                UUID.randomUUID().toString(),
                type
        );

        Vehicle lastVehicle = intersection.getLane().getLastVehicle();
        if (lastVehicle != null) {
            newVehicle.setPosition(lastVehicle.getPosition() - Intersection.VEHICLE_SPACING);
        }
        // If no last vehicle, position will be the default -1 from the constructor

        intersection.getLane().addVehicle(newVehicle);
    }
}