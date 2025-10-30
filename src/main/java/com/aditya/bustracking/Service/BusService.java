package com.aditya.bustracking.Service;

import com.aditya.bustracking.Model.Bus;
import com.aditya.bustracking.Model.LocationUpdate;
import com.aditya.bustracking.Repository.BusRepository;
import com.aditya.bustracking.Repository.LocationUpdateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class BusService {

    @Autowired
    private BusRepository busRepository;

    @Autowired
    private LocationUpdateRepository locationUpdateRepository;

    @Autowired
    private UserService userService;

    public Bus createBus(Bus bus) {
        return busRepository.save(bus);
    }

    public List<Bus> getAllBuses() {
        return busRepository.findAll();
    }

    public Optional<Bus> getBusById(String id) {
        return busRepository.findById(id);
    }

    public Optional<Bus> getBusByNumber(String busNumber) {
        return busRepository.findByBusNumber(busNumber);
    }

    // ✅ Find buses assigned to a driver using username instead of ID
    public List<Bus> getBusesByDriverUsername(String username) {
        return busRepository.findByDriverId(username);
    }

    public Bus updateBusStatus(String busId, Bus.BusStatus status) {
        Optional<Bus> busOpt = busRepository.findById(busId);
        if (busOpt.isPresent()) {
            Bus bus = busOpt.get();
            bus.setCurrentStatus(status);
            bus.setLastUpdated(LocalTime.now());
            return busRepository.save(bus);
        }
        return null;
    }

    public LocationUpdate updateBusLocation(String busId, Double latitude, Double longitude, Double speed, String driverUsername) {
        Optional<Bus> busOpt = busRepository.findById(busId);
        if (busOpt.isPresent()) {
            Bus bus = busOpt.get();

            bus.setCurrentLocation(new GeoJsonPoint(longitude, latitude));
            bus.setCurrentSpeed(speed);
            bus.setLastUpdated(LocalTime.now());
            busRepository.save(bus);

            LocationUpdate locationUpdate = new LocationUpdate();
            locationUpdate.setBusId(busId);
            locationUpdate.setBusNumber(bus.getBusNumber());
            locationUpdate.setLocation(new GeoJsonPoint(longitude, latitude));
            locationUpdate.setSpeed(speed);
            locationUpdate.setDriverUsername(driverUsername);

            return locationUpdateRepository.save(locationUpdate);
        }
        return null;
    }

    // ✅ Get the most recent location update for a bus
    public LocationUpdate getCurrentBusLocation(String busId) {
        List<LocationUpdate> updates = locationUpdateRepository.findByBusIdOrderByTimestampDesc(busId);
        if (!updates.isEmpty()) {
            return updates.get(0);
        }
        return null;
    }

    // ✅ Get nearby buses within a max distance (in km)
    public List<Bus> getNearbyBuses(Double latitude, Double longitude, Double maxDistance) {
        List<Bus> allBuses = busRepository.findAll();
        return allBuses.stream()
                .filter(bus -> bus.getCurrentLocation() != null &&
                        calculateDistance(latitude, longitude,
                                bus.getCurrentLocation().getY(), bus.getCurrentLocation().getX()) <= maxDistance)
                .toList();
    }

    // ✅ Calculate distance between two points (Haversine formula)
    public double calculateDistance(Double lat1, Double lon1, double lat2, double lon2) {
        final int EARTH_RADIUS_KM = 6371;

        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);

        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return EARTH_RADIUS_KM * c;
    }

    // ✅ Get bus location history (already fine)
    public List<LocationUpdate> getBusLocationHistory(String busId) {
        return locationUpdateRepository.findByBusIdOrderByTimestampDesc(busId);
    }

    public void saveBus(Bus bus) {
        busRepository.save(bus);
    }
}
