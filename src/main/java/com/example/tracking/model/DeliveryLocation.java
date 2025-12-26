package com.example.tracking.model;

public class DeliveryLocation {
    private String orderId;
    private String agentId;
    private double latitude;
    private double longitude;

    public DeliveryLocation() {
    }

    public DeliveryLocation(String orderId, String agentId, double latitude, double longitude) {
        this.orderId = orderId;
        this.agentId = agentId;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // Getters and Setters
    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getAgentId() {
        return agentId;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }
}
