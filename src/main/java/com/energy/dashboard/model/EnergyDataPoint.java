package com.energy.dashboard.model;

public class EnergyDataPoint {

    private String date;
    private double generation;
    private double consumption;

    public EnergyDataPoint() {}

    public EnergyDataPoint(String date, double generation, double consumption) {
        this.date = date;
        this.generation = generation;
        this.consumption = consumption;
    }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public double getGeneration() { return generation; }
    public void setGeneration(double generation) { this.generation = generation; }

    public double getConsumption() { return consumption; }
    public void setConsumption(double consumption) { this.consumption = consumption; }
}
