package com.Simulation.model;

import java.util.concurrent.ThreadLocalRandom;

public enum VehicleType {
    CAR,
    BUS,
    BIKE;

    public static VehicleType random() {
        return values()[ThreadLocalRandom.current().nextInt(values().length)];
    }
}