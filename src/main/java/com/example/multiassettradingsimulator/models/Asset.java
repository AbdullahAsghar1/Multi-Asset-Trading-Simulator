package com.example.multiassettradingsimulator.models;

public abstract class Asset {
    private String name;
    private String symbol;
    private double currentPrice;
    private double marketCap;
    private double priceMovementPercentage = 0.0;

    public Asset(String name, String symbol, double currentPrice, double marketCap) {
        if (currentPrice < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.name = name;
        this.symbol = symbol;
        this.currentPrice = currentPrice;
        this.marketCap = marketCap;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(double currentPrice) {
        if (currentPrice < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.currentPrice = currentPrice;
    }

    public double getMarketCap() {
        return marketCap;
    }

    public void setMarketCap(double marketCap) {
        this.marketCap = marketCap;
    }

    public abstract double calculateValue(double quantity);

    public abstract void displayAssetInfo();

    public abstract void fluctuatePrice();

    @Override
    public String toString(){
        return "AssetName: " + getName() + " || Symbol: " + getSymbol() + " || Current Price: " + getCurrentPrice();
    }

    public double getPriceMovementPercentage() {
        return priceMovementPercentage;
    }

    public void setPriceMovementPercentage(double priceMovementPercentage) {
        this.priceMovementPercentage = priceMovementPercentage;
    }

}
