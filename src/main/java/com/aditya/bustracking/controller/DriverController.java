package com.aditya.bustracking.controller;

import com.aditya.bustracking.Dto.BusStatusUpdateRequest;
import com.aditya.bustracking.Dto.LocationUpdateRequest;
import com.aditya.bustracking.Model.Bus;
import com.aditya.bustracking.Model.LocationUpdate;
import com.aditya.bustracking.Service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/driver")
@CrossOrigin(origins = "*")
public class DriverController {

    @Autowired
    private BusService busService;

    /**
     * ✅ Get all buses assigned to this driver.
     * Uses the username from the JWT token (Authentication object).
     */
    @GetMapping("/my-buses")
    public ResponseEntity<List<Bus>> getMyBuses(Authentication authentication) {
        String driverUsername = authentication.getName();
        List<Bus> buses = busService.getBusesByDriverUsername(driverUsername);
        return ResponseEntity.ok(buses);
    }

    /**
     * ✅ Update bus status (e.g., STARTED, ON_ROUTE, STOPPED).
     * Only the driver who owns the bus can perform this action.
     */
    @PutMapping("/buses/{busId}/status")
    public ResponseEntity<?> updateBusStatus(@PathVariable String busId,
                                             @Valid @RequestBody BusStatusUpdateRequest request,
                                             Authentication authentication) {
        String driverUsername = authentication.getName();

        Optional<Bus> busOpt = busService.getBusById(busId);
        if (busOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Bus bus = busOpt.get();

        // 🔒 Verify this driver owns the bus
        if (!bus.getDriverName().equals(driverUsername)) {
            return ResponseEntity.status(403).body("Unauthorized: This bus is not assigned to you");
        }

        Bus updatedBus = busService.updateBusStatus(busId, request.getStatus());
        return ResponseEntity.ok(updatedBus);
    }

    /**
     * ✅ Update current location of the bus.
     */
    @PostMapping("/buses/{busId}/location")
    public ResponseEntity<?> updateBusLocation(@PathVariable String busId,
                                               @Valid @RequestBody LocationUpdateRequest request,
                                               Authentication authentication) {
        String driverUsername = authentication.getName();
        System.out.println(driverUsername);

        Optional<Bus> busOpt = busService.getBusByNumber(busId);
        if (busOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Bus bus = busOpt.get();
        System.out.println(bus.getDriverId());

        if(request.getLatitude() != null && request.getLongitude()!=null){
            bus.setCurrentLocation(new GeoJsonPoint(request.getLongitude(), request.getLatitude()));
        }

        bus.setCurrentSpeed(request.getSpeed());
        bus.setLastUpdated(LocalTime.now());
        bus.setCurrentStatus(Bus.BusStatus.RUNNING);
        busService.saveBus(bus);
        return ResponseEntity.ok("Bus location updated successfully");
    }

    /**
     * ✅ Get full location history of a bus (only for its driver).
     */
    @GetMapping("/buses/{busId}/location-history")
    public ResponseEntity<?> getLocationHistory(@PathVariable String busId,
                                                Authentication authentication) {
        String driverUsername = authentication.getName();

        Optional<Bus> busOpt = busService.getBusById(busId);
        if (busOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Bus bus = busOpt.get();

        if (!bus.getDriverName().equals(driverUsername)) {
            return ResponseEntity.status(403).body("Unauthorized: This bus is not assigned to you");
        }

        return ResponseEntity.ok(busService.getBusLocationHistory(busId));
    }
}
