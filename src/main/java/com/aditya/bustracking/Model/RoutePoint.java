package com.aditya.bustracking.Model;

public class RoutePoint {
    private double latitude;
    private double longitude;
    private String name;     // Stop name
    private int order;       // Stop order number (1, 2, 3...)
    private String address;  // Optional

    public RoutePoint() {}

    public RoutePoint(double latitude, double longitude, String name, int order, String address) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.name = name;
        this.order = order;
        this.address = address;
    }

    // Getters & Setters
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getOrder() { return order; }
    public void setOrder(int order) { this.order = order; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
