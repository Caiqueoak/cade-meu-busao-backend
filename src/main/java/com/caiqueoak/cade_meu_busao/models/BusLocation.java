package com.caiqueoak.cade_meu_busao.models;

public class BusLocation {
    private int prefix;
    private boolean isAccessible;
    private String updatedAt;
    private double latitude;
    private double longitude;

    public int getPrefix() { return prefix; }

    public void setPrefix(int prefix) { this.prefix = prefix; }

    public boolean isAccessible() { return isAccessible; }

    public void setAccessible(boolean accessible) { isAccessible = accessible; }

    public String getUpdatedAt() { return updatedAt; }

    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }

    public double getLatitude() { return latitude; }

    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }

    public void setLongitude(double longitude) { this.longitude = longitude; }
}
