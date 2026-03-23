package com.iamnana.consumer;

public class RiderLocation {
    private String riderId;
    private double logitude;
    private double latitude;

    public RiderLocation() {
    }

    public RiderLocation(String riderId, double logitude, double latitude) {
        this.riderId = riderId;
        this.logitude = logitude;
        this.latitude = latitude;
    }

    public String getRiderId() {
        return riderId;
    }

    public void setRiderId(String riderId) {
        this.riderId = riderId;
    }

    public double getLogitude() {
        return logitude;
    }

    public void setLogitude(double logitude) {
        this.logitude = logitude;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }
}
