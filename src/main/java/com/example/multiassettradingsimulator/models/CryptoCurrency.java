package com.example.multiassettradingsimulator.models;

public class CryptoCurrency extends Asset{

    private String blockchainType;
    private double volatilityRate;

    public CryptoCurrency(String name, String symbol, double currentPrice, double marketCap, String blockchainType, double volatilityRate) {
        super(name, symbol, currentPrice, marketCap);
        this.blockchainType = blockchainType;
        this.volatilityRate = volatilityRate;
    }

    @Override
    public double calculateValue(double quantity) {
        return getCurrentPrice() * quantity;
    }

    @Override
    public void displayAssetInfo() {
        System.out.println(
                super.toString() + " || " +
                        "Asset Type: Crypto Currency || " +
                        "BlockChain type: " + getBlockchainType() + " || " +
                        "Volatility Rate: " + getVolatilityRate()
        );
    }

    @Override
    public void fluctuatePrice() {
        java.util.Random rand = new java.util.Random();
        double change = (rand.nextDouble() * getVolatilityRate()) - (getVolatilityRate() / 2);

        setCurrentPrice(getCurrentPrice() * (change + 1));
        setMarketCap(getMarketCap() * (change + 1));


        setPriceMovementPercentage(change * 100);
    }

    public String getBlockchainType() {
        return blockchainType;
    }

    public void setBlockchainType(String blockchainType) {
        this.blockchainType = blockchainType;
    }

    public double getVolatilityRate() {
        return volatilityRate;
    }

    public void setVolatilityRate(double volatilityRate) {
        this.volatilityRate = volatilityRate;
    }

    public String getAssetType() { return "Crypto"; }
    public String getDailyChange() { return "0.0%"; }
}
