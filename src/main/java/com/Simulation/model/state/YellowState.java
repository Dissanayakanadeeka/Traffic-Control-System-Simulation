package com.Simulation.model.state;

public class YellowState extends SignalState {

    @Override
    public String getColor() {
        return "YELLOW";
    }

    @Override
    public int getDuration() {
        return 1;
    }

    @Override
    public SignalState next() {
        return new RedState();
    }
}
