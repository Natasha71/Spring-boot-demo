package com.example;

public class GasEngine implements Engine {
    private Starter starter;
    private SparkPlug sparkPlug;
    private String fuelType;

    public GasEngine(Starter starter, SparkPlug sparkPlug, String fuelType) {
        this.starter = starter;
        this.sparkPlug = sparkPlug;
        this.fuelType = fuelType;
    }

    @Override
    public String getType() {
        return "Gas Engine (" + fuelType + ")";
    }

    public Starter getStarter() {
        return starter;
    }

    public SparkPlug getSparkPlug() {
        return sparkPlug;
    }

    public String getFuelType() {
        return fuelType;
    }

    @Override
    public String toString() {
        return "GasEngine{" +
                "starter=" + starter +
                ", sparkPlug=" + sparkPlug +
                ", fuelType='" + fuelType + '\'' +
                '}';
    }
}
