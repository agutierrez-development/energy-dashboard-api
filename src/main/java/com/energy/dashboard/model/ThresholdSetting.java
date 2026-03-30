package com.energy.dashboard.model;

public class ThresholdSetting {

    private double threshold;

    public ThresholdSetting() {}

    public ThresholdSetting(double threshold) {
        this.threshold = threshold;
    }

    public double getThreshold() { return threshold; }
    public void setThreshold(double threshold) { this.threshold = threshold; }
}
