package com.aditya.bustracking.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Document(collection = "buses")
public class Bus {
    @Id
    private String id;

    @NotBlank
    private String busNumber;

    private String driverId;
    private String driverName;
    private String driverPhone;

    @NotBlank
    private String routeName;

    // Each route point is a bus stop with coordinates
    private List<RoutePoint> routePoints;

    private String startLocationName;
    private String endLocationName;

    // Tracking fields
    private GeoJsonPoint currentLocation;
    private Double currentSpeed;
    private LocalTime lastUpdated;

    // Timing fields
    private LocalTime morningStartTime;
    private LocalTime eveningStartTime;

    private BusStatus currentStatus; // RUNNING, NOT_RUNNING
    private boolean underMaintenance;
    private String maintenanceRemarks;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Default constructor
    public Bus() {
        this.currentStatus = BusStatus.NOT_RUNNING;
    }

    public enum BusStatus {
        RUNNING, NOT_RUNNING
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getBusNumber() { return busNumber; }
    public void setBusNumber(String busNumber) { this.busNumber = busNumber; }

    public String getDriverId() { return driverId; }
    public void setDriverId(String driverId) { this.driverId = driverId; }

    public String getDriverName() { return driverName; }
    public void setDriverName(String driverName) { this.driverName = driverName; }

    public String getDriverPhone() { return driverPhone; }
    public void setDriverPhone(String driverPhone) { this.driverPhone = driverPhone; }

    public String getRouteName() { return routeName; }
    public void setRouteName(String routeName) { this.routeName = routeName; }

    public List<RoutePoint> getRoutePoints() { return routePoints; }
    public void setRoutePoints(List<RoutePoint> routePoints) { this.routePoints = routePoints; }

    public String getStartLocationName() { return startLocationName; }
    public void setStartLocationName(String startLocationName) { this.startLocationName = startLocationName; }

    public String getEndLocationName() { return endLocationName; }
    public void setEndLocationName(String endLocationName) { this.endLocationName = endLocationName; }

    public GeoJsonPoint getCurrentLocation() { return currentLocation; }
    public void setCurrentLocation(GeoJsonPoint currentLocation) { this.currentLocation = currentLocation; }

    public Double getCurrentSpeed() { return currentSpeed; }
    public void setCurrentSpeed(Double currentSpeed) { this.currentSpeed = currentSpeed; }

    public LocalTime getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalTime lastUpdated) { this.lastUpdated = lastUpdated; }

    public LocalTime getMorningStartTime() { return morningStartTime; }
    public void setMorningStartTime(LocalTime morningStartTime) { this.morningStartTime = morningStartTime; }

    public LocalTime getEveningStartTime() { return eveningStartTime; }
    public void setEveningStartTime(LocalTime eveningStartTime) { this.eveningStartTime = eveningStartTime; }

    public BusStatus getCurrentStatus() { return currentStatus; }
    public void setCurrentStatus(BusStatus currentStatus) { this.currentStatus = currentStatus; }

    public boolean isUnderMaintenance() { return underMaintenance; }
    public void setUnderMaintenance(boolean underMaintenance) { this.underMaintenance = underMaintenance; }

    public String getMaintenanceRemarks() { return maintenanceRemarks; }
    public void setMaintenanceRemarks(String maintenanceRemarks) { this.maintenanceRemarks = maintenanceRemarks; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
