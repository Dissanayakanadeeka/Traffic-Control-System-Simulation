package com.Simulation.model;

import com.Simulation.model.state.RedState;
import com.Simulation.model.state.SignalState;

public class TrafficLight {

    private SignalState currentState;

    public TrafficLight() {
        this.currentState = new RedState();
    }

    public void changeState() {
        this.currentState = currentState.next();
    }

    public void setState(SignalState state) {
        this.currentState = state;
    }

    public String getCurrentColor() {
        return currentState.getColor();
    }

    public int getCurrentDuration() {
        return currentState.getDuration();
    }
}
