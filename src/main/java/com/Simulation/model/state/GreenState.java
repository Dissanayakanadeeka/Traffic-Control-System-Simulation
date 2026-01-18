package com.Simulation.model.state;


public class GreenState extends SignalState {

    @Override
    public String getColor() {
        return "GREEN";
    }

    @Override
    public int getDuration() {
        return 8;
    }

    @Override
    public SignalState next() {
        return new YellowState();
    }
}