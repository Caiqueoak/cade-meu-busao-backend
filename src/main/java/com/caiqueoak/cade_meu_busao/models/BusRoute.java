package com.caiqueoak.cade_meu_busao.models;

import java.util.List;

public class BusRoute {
    private String routeCode;
    private double lineId;
    private double direction;
    private String mainTerminal;
    private String secondaryTerminal;
    private int vehicleCount;
    private List<BusLocation> busesLocations;

    public String getRouteCode() { return routeCode; }

    public void setRouteCode(String routeCode) { this.routeCode = routeCode; }

    public double getLineId() { return lineId; }

    public void setLineId(double lineId) { this.lineId = lineId; }

    public double getDirection() { return direction; }

    public void setDirection(double direction) { this.direction = direction; }

    public String getMainTerminal() { return mainTerminal; }

    public void setMainTerminal(String mainTerminal) { this.mainTerminal = mainTerminal; }

    public String getSecondaryTerminal() { return secondaryTerminal; }

    public void setSecondaryTerminal(String secondaryTerminal) { this.secondaryTerminal = secondaryTerminal; }

    public int getVehicleCount() { return vehicleCount; }

    public void setVehicleCount(int vehicleCount) { this.vehicleCount = vehicleCount; }

    public List<BusLocation> getBusesLocations() { return busesLocations; }

    public void setBusesLocations(List<BusLocation> busesLocations) { this.busesLocations = busesLocations; }
}
