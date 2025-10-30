package com.aditya.bustracking.controller;


import com.aditya.bustracking.Dto.BusCreateRequest;
import com.aditya.bustracking.Model.Bus;
import com.aditya.bustracking.Model.RoutePoint;
import com.aditya.bustracking.Model.User;
import com.aditya.bustracking.Service.BusService;
import com.aditya.bustracking.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private BusService busService;

    @Autowired
    private UserService userService;

    @PostMapping("/buses")
    public ResponseEntity<?> createBus(@Valid @RequestBody BusCreateRequest request) {
        try {
            Bus bus = new Bus();
            bus.setBusNumber(request.getBusNumber());
            bus.setRouteName(request.getRouteName());
            bus.setStartLocationName(request.getStartLocationName());
            bus.setEndLocationName(request.getEndLocationName());
            bus.setMorningStartTime(request.getMorningStartTime());
            bus.setEveningStartTime(request.getEveningStartTime());
            bus.setUnderMaintenance(false);
            bus.setCurrentStatus(Bus.BusStatus.NOT_RUNNING);

            // ✅ Handle route points
            if (request.getRoutePoints() != null && !request.getRoutePoints().isEmpty()) {
                List<RoutePoint> points = request.getRoutePoints().stream()
                        .map(p -> new RoutePoint(
                                p.getLatitude(),
                                p.getLongitude(),
                                p.getName(),
                                p.getOrder(),
                                p.getAddress()
                        ))
                        .toList();
                bus.setRoutePoints(points);
            }

            // ✅ Handle driver
            if (request.getDriverId() != null && !request.getDriverId().isEmpty()) {
                Optional<User> driverOpt = userService.findByUsername(request.getDriverId());
                driverOpt.ifPresent(driver -> {
                    bus.setDriverId(driver.getUsername());
                    bus.setDriverName(driver.getName());
                    bus.setDriverPhone(driver.getPhoneNumber());
                });
            }

            Bus createdBus = busService.createBus(bus);
            return ResponseEntity.ok(createdBus);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error creating bus: " + e.getMessage());
        }
    }



    @GetMapping("/buses")
    public ResponseEntity<List<Bus>> getAllBuses() {
        return ResponseEntity.ok(busService.getAllBuses());
    }

    @GetMapping("/buses/{id}")
    public ResponseEntity<Bus> getBusById(@PathVariable String id) {
        Optional<Bus> bus = busService.getBusById(id);
        return bus.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // User Management
    @PostMapping("/users")
    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
        return ResponseEntity.ok(userService.createUser(user));
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Long>> getStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("buses", busService.getAllBuses().stream().count());
        stats.put("users", userService.getAllUsers().stream().count());
        stats.put("drivers", userService.getUsersByRole("DRIVER").stream().count());
        return ResponseEntity.ok(stats);
    }



    @GetMapping("/users/drivers")
    public ResponseEntity<List<User>> getAllDrivers() {
        return ResponseEntity.ok(userService.getUsersByRole("DRIVER"));
    }
}