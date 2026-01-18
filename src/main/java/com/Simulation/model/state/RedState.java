package com.Simulation.model.state;


public class RedState extends SignalState {

    @Override
    public String getColor() {
        return "RED";
    }

    @Override
    public int getDuration() {
        return 3; // Duration in seconds
    }

    @Override
    public SignalState next() {
        return new GreenState();
    }
}