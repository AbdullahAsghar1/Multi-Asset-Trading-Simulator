package com.example.multiassettradingsimulator.logic;

import com.example.multiassettradingsimulator.models.Asset;

public class Holding {
    private Asset asset;
    private double quantity;
    private double purchasePrice;


    public Holding(Asset asset, double quantity, double purchasePrice) {
        this.asset = asset;
        this.quantity = quantity;
        this.purchasePrice = purchasePrice;
    }

    public Asset getAsset() {
        return asset;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }


    public double getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public double calculateHoldingValue(){
        return getAsset().getCurrentPrice() * getQuantity();
    }

    @Override
    public String toString() {
        return asset.getSymbol() +
                " | Qty: " + quantity +
                " | Value: $" +
                String.format("%.2f", calculateHoldingValue());
    }

    public double calculateHoldingProfit(){

        double currentValue = calculateHoldingValue();
        double historicalCost = this.purchasePrice * this.quantity;
        return currentValue - historicalCost;

    }
}