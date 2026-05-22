package com.example.multiassettradingsimulator.models;

public class Forex extends Asset {
    private String baseCurrency;
    private String quoteCurrency;
    private double pipValue;

    public Forex(String name, String symbol, double currentPrice, double marketCap, String baseCurrency, String quoteCurrency, double pipValue) {
        super(name, symbol, currentPrice, marketCap);
        this.baseCurrency = baseCurrency;
        this.quoteCurrency = quoteCurrency;
        this.pipValue = pipValue;
    }

    @Override
    public double calculateValue(double quantity) {
        return getCurrentPrice() * quantity;
    }

    @Override
    public void displayAssetInfo() {
        System.out.println(super.toString() +
                " || Type: Forex || Pair: " +
                baseCurrency + "/" + quoteCurrency +
                " || Pip Value: " + pipValue);
    }

    @Override
    public void fluctuatePrice() {
        java.util.Random rand = new java.util.Random();
        double changePercentage = (rand.nextDouble() * 0.01) - 0.005;

        double oldPrice = getCurrentPrice();
        double newPrice = oldPrice * (1 + changePercentage);

        setCurrentPrice(newPrice);
        setPriceMovementPercentage(changePercentage * 100);
    }


    public String getBaseCurrency() { return baseCurrency; }
    public String getQuoteCurrency() { return quoteCurrency; }
    public String getAssetType() { return "Forex"; }
    public String getVolatilityRateStr() { return "1.0%"; }
    public String getDailyChange() { return "0.0%"; }
    public double getVolatilityRate() { return 0.01; }
}