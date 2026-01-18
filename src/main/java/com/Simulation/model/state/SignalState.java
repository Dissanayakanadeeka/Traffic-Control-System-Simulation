package com.Simulation.model.state;

public abstract class SignalState {

    public abstract String getColor();

    public abstract int getDuration();

    public abstract SignalState next();
}
