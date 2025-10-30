package com.aditya.bustracking.Dto;

public class RoutePointDto {
    private double latitude;
    private double longitude;
    private String name;
    private int order;
    private String address;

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
