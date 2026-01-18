package com.Simulation.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
    map.put("signal", trafficService.getIntersection().getTrafficLight().getCurrentColor());

    var vehicles = trafficService.getIntersection().getLane().getVehicles();
    var vehicleList = vehicles.stream()
            .map(v -> Map.of(
                    "id", v.getId(),
                    "type", v.getType().name(),
                    "position", v.getPosition()))
            .toList();

    map.put("vehicles", vehicleList);
    return map;
}



    // POST to manually change the traffic light
    @PostMapping("/signal/next")
    public void changeSignal() {
        trafficService.changeSignal();
    }

    // POST to add a new vehicle
    @PostMapping("/vehicle/add")
    public void addVehicle(@RequestParam VehicleType type) {
        trafficService.addVehicle(type);
    }

    @GetMapping("/test")
    public String test() {
        return "Controller works!";
    }

}