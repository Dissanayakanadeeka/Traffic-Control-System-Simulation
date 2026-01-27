package com.Simulation.model;

import java.util.ArrayList;
import java.util.List;

import com.Simulation.model.state.GreenState;
import com.Simulation.model.state.RedState;
import com.Simulation.model.state.YellowState;

public class Intersection {

    public static final int LANE_LENGTH = 12;
    public static final int JUNCTION_POSITION = 6;
    public static final int HORIZONTAL_STOP_POSITION = JUNCTION_POSITION - 2;
    public static final int VERTICAL_STOP_POSITION = JUNCTION_POSITION - 2;
    public static final int VEHICLE_SPACING = 3;
    public static final int VEHICLE_LENGTH = 2;

    private final TrafficLight horizontalLight;
    private final TrafficLight verticalLight;
    private final Lane horizontalLane;
    private final Lane verticalLane;
    private SignalPhase signalPhase;

    public Intersection() {
        this.horizontalLight = new TrafficLight();
        this.verticalLight = new TrafficLight();
        this.horizontalLane = new Lane();
        this.verticalLane = new Lane();
        this.signalPhase = SignalPhase.HORIZONTAL_GREEN;
        applySignalPhase();
    }

    public void tick() {
        processLane(horizontalLane, horizontalLight, HORIZONTAL_STOP_POSITION);
        processLane(verticalLane, verticalLight, VERTICAL_STOP_POSITION);
    }

    public void advanceSignals() {
        signalPhase = signalPhase.next();
        applySignalPhase();
    }

    public TrafficLight getHorizontalLight() {
        return horizontalLight;
    }

    public TrafficLight getVerticalLight() {
        return verticalLight;
    }

    public Lane getHorizontalLane() {
        return horizontalLane;
    }

    public Lane getVerticalLane() {
        return verticalLane;
    }

    public Lane getLane(LaneDirection direction) {
        return direction == LaneDirection.HORIZONTAL ? horizontalLane : verticalLane;
    }

    private void processLane(Lane lane, TrafficLight light, int stopPosition) {
        List<Vehicle> vehiclesToProcess = new ArrayList<>(lane.getVehicles());

        for (int i = 0; i < vehiclesToProcess.size(); i++) {
            Vehicle vehicle = vehiclesToProcess.get(i);

            if ("GREEN".equals(light.getCurrentColor())) {
                vehicle.setPosition(vehicle.getPosition() + 1);
                continue;
            }

            if (vehicle.getPosition() > stopPosition) {
                vehicle.setPosition(vehicle.getPosition() + 1);
                continue;
            }

            if (i == 0) {
                if (vehicle.getPosition() < stopPosition) {
                    int nextPosition = vehicle.getPosition() + 1;
                    vehicle.setPosition(Math.min(nextPosition, stopPosition));
                }
            } else {
                Vehicle front = vehiclesToProcess.get(i - 1);
                int maxPosition = Math.min(front.getPosition() - VEHICLE_SPACING, stopPosition);

                if (vehicle.getPosition() < maxPosition) {
                    vehicle.setPosition(vehicle.getPosition() + 1);
                } else if (vehicle.getPosition() > maxPosition) {
                    vehicle.setPosition(maxPosition);
                }
            }
        }

        lane.clearVehicles();
        vehiclesToProcess.stream()
            .filter(v -> v.getPosition() <= LANE_LENGTH)
            .forEach(lane::addVehicle);
    }

    private void applySignalPhase() {
        switch (signalPhase) {
            case HORIZONTAL_GREEN -> {
                horizontalLight.setState(new GreenState());
                verticalLight.setState(new RedState());
            }
            case HORIZONTAL_YELLOW -> {
                horizontalLight.setState(new YellowState());
                verticalLight.setState(new RedState());
            }
            case VERTICAL_GREEN -> {
                horizontalLight.setState(new RedState());
                verticalLight.setState(new GreenState());
            }
            case VERTICAL_YELLOW -> {
                horizontalLight.setState(new RedState());
                verticalLight.setState(new YellowState());
            }
        }
    }

    private enum SignalPhase {
        HORIZONTAL_GREEN,
        HORIZONTAL_YELLOW,
        VERTICAL_GREEN,
        VERTICAL_YELLOW;

        public SignalPhase next() {
            return switch (this) {
                case HORIZONTAL_GREEN -> HORIZONTAL_YELLOW;
                case HORIZONTAL_YELLOW -> VERTICAL_GREEN;
                case VERTICAL_GREEN -> VERTICAL_YELLOW;
                case VERTICAL_YELLOW -> HORIZONTAL_GREEN;
            };
        }
    }
}
