package com.aditya.bustracking.Dto;


import com.aditya.bustracking.Model.Bus;

public class BusStatusUpdateRequest {
    private Bus.BusStatus status;
    private String reason;

    // Getters and Setters
    public Bus.BusStatus getStatus() { return status; }
    public void setStatus(Bus.BusStatus status) { this.status = status; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
