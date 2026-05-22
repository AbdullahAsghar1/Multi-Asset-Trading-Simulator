package com.example.multiassettradingsimulator.models;

public class Stock extends Asset{
    private String companySector;
    private double outstandingShares;
    private double dividendYield;

    public Stock(String name, String symbol, double currentPrice, double marketCap, String companySector, double outstandingShares, double dividendYield) {
        super(name, symbol, currentPrice, marketCap);
        this.companySector = companySector;
        this.outstandingShares = outstandingShares;
        this.dividendYield = dividendYield;
    }

    @Override
    public double calculateValue(double quantity) {
        return (quantity * getCurrentPrice());
    }

    @Override
    public void displayAssetInfo() {
            System.out.println(
                    super.toString() + " || " +
                    "Asset Type: Stock || " +
                    "Company Sector: " + getCompanySector() + " || " +
                    "OutStandingShares: " + getOutstandingShares() + " || " +
                    "Dividend Yield: " + getDividendYield() + " "
            );
    }

    @Override
    public void fluctuatePrice() {
        java.util.Random rand = new java.util.Random();
        double newPercentage = (rand.nextDouble() * 0.04) - 0.02;

        double oldPrice = getCurrentPrice();
        double newPrice = oldPrice * (1 + newPercentage);

        setCurrentPrice(newPrice);
        setMarketCap(getCurrentPrice() * getOutstandingShares());


        setPriceMovementPercentage(newPercentage * 100);
    }

    public double calculateDividend(double quantity){
            return (getCurrentPrice() * getDividendYield()) * quantity;
    }

    public String getCompanySector() {
        return companySector;
    }

    public void setCompanySector(String companySector) {
        this.companySector = companySector;
    }

    public double getOutstandingShares() {
        return outstandingShares;
    }

    public void setOutstandingShares(double outstandingShares) {
        this.outstandingShares = outstandingShares;
    }

    public double getDividendYield() {
        return dividendYield;
    }

    public void setDividendYield(double dividendYield) {
        this.dividendYield = dividendYield;
    }

    public String getAssetType() { return "Stock"; }
    public String getDailyChange() { return "0.0%"; }

    public String getVolatilityRateStr() { return "4.0%"; }
    public double getVolatilityRate() { return 0.04; }
}
