package com.Simulation.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Simulation.model.Intersection;
import com.Simulation.model.LaneDirection;
import com.Simulation.model.Vehicle;
import com.Simulation.model.VehicleType;
import com.Simulation.service.TrafficService;

@RestController
@RequestMapping("/api/traffic")
public class TrafficController {

    private final TrafficService trafficService;

    public TrafficController(TrafficService trafficService) {
        this.trafficService = trafficService;
    }

    // GET current simulation status
    @GetMapping("/status")
    public Map<String, Object> getStatus() {
        Map<String, Object> map = new HashMap<>();
        Intersection intersection = trafficService.getIntersection();

        map.put("signals", Map.of(
                "horizontal", intersection.getHorizontalLight().getCurrentColor(),
                "vertical", intersection.getVerticalLight().getCurrentColor()
        ));

        map.put("vehicles", Map.of(
                "horizontal", toVehicleList(intersection.getHorizontalLane().getVehicles()),
                "vertical", toVehicleList(intersection.getVerticalLane().getVehicles())
        ));

        map.put("config", Map.of(
                "laneLength", Intersection.LANE_LENGTH,
                "junctionPosition", Intersection.JUNCTION_POSITION,
                "stopPositions", Map.of(
                        "horizontal", Intersection.HORIZONTAL_STOP_POSITION,
                        "vertical", Intersection.VERTICAL_STOP_POSITION
                )
        ));
        return map;
    }

    private List<Map<String, Object>> toVehicleList(List<Vehicle> vehicles) {
        return vehicles.stream()
                .map(v -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", v.getId());
                    map.put("type", v.getType().name());
                    map.put("position", v.getPosition());
                    return map;
                })
                .toList();
    }


    // POST to manually change the traffic light
    @PostMapping("/signal/next")
    public void changeSignal() {
        trafficService.changeSignal();
    }

    // POST to add a new vehicle
    @PostMapping("/vehicle/add")
    public void addVehicle(
            @RequestParam VehicleType type,
            @RequestParam(defaultValue = "HORIZONTAL") LaneDirection direction
    ) {
        trafficService.addVehicle(type, direction);
    }

    @GetMapping("/test")
    public String test() {
        return "Controller works!";
    }

}
