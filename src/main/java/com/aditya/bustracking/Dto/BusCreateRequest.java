package com.aditya.bustracking.Dto;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalTime;
import java.util.List;

public class BusCreateRequest {

    @NotBlank
    private String busNumber;

    private String driverId;
    private String routeName;
    private String startLocationName;
    private String endLocationName;
    private LocalTime morningStartTime;
    private LocalTime eveningStartTime;

    private List<RoutePointDto> routePoints; // ✅ Added route points

    // Getters & Setters
    public String getBusNumber() { return busNumber; }
    public void setBusNumber(String busNumber) { this.busNumber = busNumber; }

    public String getDriverId() { return driverId; }
    public void setDriverId(String driverId) { this.driverId = driverId; }

    public String getRouteName() { return routeName; }
    public void setRouteName(String routeName) { this.routeName = routeName; }

    public String getStartLocationName() { return startLocationName; }
    public void setStartLocationName(String startLocationName) { this.startLocationName = startLocationName; }

    public String getEndLocationName() { return endLocationName; }
    public void setEndLocationName(String endLocationName) { this.endLocationName = endLocationName; }

    public LocalTime getMorningStartTime() { return morningStartTime; }
    public void setMorningStartTime(LocalTime morningStartTime) { this.morningStartTime = morningStartTime; }

    public LocalTime getEveningStartTime() { return eveningStartTime; }
    public void setEveningStartTime(LocalTime eveningStartTime) { this.eveningStartTime = eveningStartTime; }

    public List<RoutePointDto> getRoutePoints() { return routePoints; }
    public void setRoutePoints(List<RoutePointDto> routePoints) { this.routePoints = routePoints; }
}
