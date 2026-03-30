package com.energy.dashboard.model;

import java.util.List;

public class MonthlyOverview {

    private String month;
    private double totalGeneration;
    private double totalConsumption;
    private double exportToGrid;

    public MonthlyOverview() {}

    public MonthlyOverview(String month, double totalGeneration, double totalConsumption, double exportToGrid) {
        this.month = month;
        this.totalGeneration = totalGeneration;
        this.totalConsumption = totalConsumption;
        this.exportToGrid = exportToGrid;
    }

    public String getMonth() { return month; }
    public void setMonth(String month) { this.month = month; }

    public double getTotalGeneration() { return totalGeneration; }
    public void setTotalGeneration(double totalGeneration) { this.totalGeneration = totalGeneration; }

    public double getTotalConsumption() { return totalConsumption; }
    public void setTotalConsumption(double totalConsumption) { this.totalConsumption = totalConsumption; }

    public double getExportToGrid() { return exportToGrid; }
    public void setExportToGrid(double exportToGrid) { this.exportToGrid = exportToGrid; }
}
