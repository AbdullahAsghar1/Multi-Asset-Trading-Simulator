package com.example.multiassettradingsimulator.models;

public class Commodity extends Asset {
    private String unitOfMeasure;
    private double storageCost;

    public Commodity(String name, String symbol, double currentPrice, double marketCap, String unitOfMeasure, double storageCost) {
        super(name, symbol, currentPrice, marketCap);
        this.unitOfMeasure = unitOfMeasure;
        this.storageCost = storageCost;
    }

    @Override
    public double calculateValue(double quantity) {

        return getCurrentPrice() * quantity;
    }

    @Override
    public void displayAssetInfo() {
        System.out.println(super.toString() + " || Type: Commodity || Unit: " + unitOfMeasure + " || Storage Cost: " + storageCost);
    }

    @Override
    public void fluctuatePrice() {
        java.util.Random rand = new java.util.Random();


        double changePercentage = (rand.nextDouble() * 0.03) - 0.015;

        double oldPrice = getCurrentPrice();
        double newPrice = oldPrice * (1 + changePercentage);

        setCurrentPrice(newPrice);


        setMarketCap(newPrice * 1000000);


        setPriceMovementPercentage(changePercentage * 100);
    }


    public String getUnitOfMeasure() { return unitOfMeasure; }
    public double getStorageCost() { return storageCost; }

    public String getAssetType() { return "Commodity"; }
    public String getVolatilityRateStr() { return "3.0%"; }
    public String getDailyChange() { return "0.0%"; }
    public double getVolatilityRate() { return 0.03; }
}
