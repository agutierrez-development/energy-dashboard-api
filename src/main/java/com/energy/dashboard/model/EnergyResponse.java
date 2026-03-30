package com.energy.dashboard.model;

import java.util.List;

public class EnergyResponse {

    private List<EnergyDataPoint> dataPoints;
    private double totalGeneration;
    private double totalConsumption;
    private double exportToGrid;
    private double minDailyGeneration;
    private double maxDailyGeneration;
    private double minDailyConsumption;
    private double maxDailyConsumption;
    private MonthlyOverview monthlyOverview;

    public EnergyResponse() {}

    public List<EnergyDataPoint> getDataPoints() { return dataPoints; }
    public void setDataPoints(List<EnergyDataPoint> dataPoints) { this.dataPoints = dataPoints; }

    public double getTotalGeneration() { return totalGeneration; }
    public void setTotalGeneration(double totalGeneration) { this.totalGeneration = totalGeneration; }

    public double getTotalConsumption() { return totalConsumption; }
    public void setTotalConsumption(double totalConsumption) { this.totalConsumption = totalConsumption; }

    public double getExportToGrid() { return exportToGrid; }
    public void setExportToGrid(double exportToGrid) { this.exportToGrid = exportToGrid; }

    public double getMinDailyGeneration() { return minDailyGeneration; }
    public void setMinDailyGeneration(double minDailyGeneration) { this.minDailyGeneration = minDailyGeneration; }

    public double getMaxDailyGeneration() { return maxDailyGeneration; }
    public void setMaxDailyGeneration(double maxDailyGeneration) { this.maxDailyGeneration = maxDailyGeneration; }

    public double getMinDailyConsumption() { return minDailyConsumption; }
    public void setMinDailyConsumption(double minDailyConsumption) { this.minDailyConsumption = minDailyConsumption; }

    public double getMaxDailyConsumption() { return maxDailyConsumption; }
    public void setMaxDailyConsumption(double maxDailyConsumption) { this.maxDailyConsumption = maxDailyConsumption; }

    public MonthlyOverview getMonthlyOverview() { return monthlyOverview; }
    public void setMonthlyOverview(MonthlyOverview monthlyOverview) { this.monthlyOverview = monthlyOverview; }
}
