package com.Simulation.model;

import java.util.ArrayList;
import java.util.List;

public class Intersection {

    public static final int LANE_LENGTH = 10; // How many "units" long the lane is
    public static final int VEHICLE_STOP_POSITION = 5; // Where the first vehicle stops at a red/yellow light
    public static final int VEHICLE_SPACING = 3; // Spacing between stopped vehicles
    public static final int VEHICLE_LENGTH = 2;

    private TrafficLight trafficLight;
    private Lane lane;

    public Intersection() {
        this.trafficLight = new TrafficLight();
        this.lane = new Lane();
    }

    public void tick() {
    List<Vehicle> vehiclesToProcess = new ArrayList<>(lane.getVehicles());

    for (int i = 0; i < vehiclesToProcess.size(); i++) {
        
        Vehicle vehicle = vehiclesToProcess.get(i);


        // 🟢 GREEN LIGHT → everyone moves
        if ("GREEN".equals(trafficLight.getCurrentColor())) {
            vehicle.setPosition(vehicle.getPosition() + 1);
            continue;
        }

        // 🔴🟡 RED or YELLOW
        if (i == 0) {
            // First vehicle
            if (vehicle.getPosition() < VEHICLE_STOP_POSITION) {
                vehicle.setPosition(vehicle.getPosition() + 1);
            }
            // 🚫 DO NOTHING if it already passed stop line
        } else {
            Vehicle front = vehiclesToProcess.get(i - 1);
            int targetPosition = front.getPosition() - VEHICLE_SPACING;

            if (vehicle.getPosition() > targetPosition) {
                vehicle.setPosition(targetPosition);
            }
        }
    }

    // 🚗 Remove vehicles that passed the intersection
    lane.clearVehicles();
    vehiclesToProcess.stream()
        .filter(v -> v.getPosition() <= LANE_LENGTH)
        .forEach(lane::addVehicle);
}


    public TrafficLight getTrafficLight() {
        return trafficLight;
    }

    public Lane getLane() {
        return lane;
    }
}