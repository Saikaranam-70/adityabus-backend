package com.aditya.bustracking.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import java.time.LocalDateTime;

@Document(collection = "location_updates")
public class LocationUpdate {

    @Id
    private String id;

    private String busId;
    private String busNumber;
    private GeoJsonPoint location;
    private Double speed;
    private LocalDateTime timestamp;

    // ✅ Store driver username (from JWT token)
    private String driverUsername;

    public LocationUpdate() {
        this.timestamp = LocalDateTime.now();
    }

    // ✅ Getters and Setters
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public String getBusId() {
        return busId;
    }
    public void setBusId(String busId) {
        this.busId = busId;
    }

    public String getBusNumber() {
        return busNumber;
    }
    public void setBusNumber(String busNumber) {
        this.busNumber = busNumber;
    }

    public GeoJsonPoint getLocation() {
        return location;
    }
    public void setLocation(GeoJsonPoint location) {
        this.location = location;
    }

    public Double getSpeed() {
        return speed;
    }
    public void setSpeed(Double speed) {
        this.speed = speed;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getDriverUsername() {
        return driverUsername;
    }
    public void setDriverUsername(String driverUsername) {
        this.driverUsername = driverUsername;
    }
}
