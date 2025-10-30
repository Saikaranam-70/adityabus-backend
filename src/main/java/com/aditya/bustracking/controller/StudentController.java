package com.aditya.bustracking.controller;

import com.aditya.bustracking.Model.Bus;
import com.aditya.bustracking.Model.LocationUpdate;
import com.aditya.bustracking.Service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/student")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private BusService busService;

    @GetMapping("/buses")
    public ResponseEntity<List<Bus>> getAllBuses() {
        return ResponseEntity.ok(busService.getAllBuses());
    }

    @GetMapping("/buses/{busNumber}")
    public ResponseEntity<Bus> getBusByNumber(@PathVariable String busNumber) {
        Optional<Bus> bus = busService.getBusByNumber(busNumber);
        return bus.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buses/{busId}/current-location")
    public ResponseEntity<LocationUpdate> getCurrentBusLocation(@PathVariable String busId) {
        LocationUpdate location = busService.getCurrentBusLocation(busId);
        return location != null ? ResponseEntity.ok(location) : ResponseEntity.notFound().build();
    }

    @GetMapping("/buses/{busId}/location-history")
    public ResponseEntity<List<LocationUpdate>> getBusLocationHistory(@PathVariable String busId) {
        return ResponseEntity.ok(busService.getBusLocationHistory(busId));
    }

    @GetMapping("/buses/nearby")
    public ResponseEntity<List<Bus>> getNearbyBuses(@RequestParam Double latitude,
                                                    @RequestParam Double longitude,
                                                    @RequestParam(defaultValue = "5.0") Double maxDistance) {
        return ResponseEntity.ok(busService.getNearbyBuses(latitude, longitude, maxDistance));
    }

    @GetMapping("/buses/{busId}/distance")
    public ResponseEntity<Double> calculateDistance(@PathVariable String busId,
                                                    @RequestParam Double studentLat,
                                                    @RequestParam Double studentLon) {
        Optional<Bus> busOpt = busService.getBusById(busId);
        if (busOpt.isPresent() && busOpt.get().getCurrentLocation() != null) {
            Bus bus = busOpt.get();
            double distance = busService.calculateDistance(
                    studentLat, studentLon,
                    bus.getCurrentLocation().getY(), bus.getCurrentLocation().getX()
            );
            return ResponseEntity.ok(distance);
        }
        return ResponseEntity.notFound().build();
    }


}