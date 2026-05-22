package com.example.multiassettradingsimulator.logic;

import com.example.multiassettradingsimulator.models.Asset;

import java.util.ArrayList;


public class Portfolio {
    private int portfolioID;
    private double totalValue;
    private ArrayList<Holding> holdings;
    private static int idCounter = 1000;

    public Portfolio() {
        this.portfolioID = idCounter++ ;
        this.totalValue = 0.0;
        holdings = new ArrayList<>();
    }

    public void updateHoldings(){
        double currentTotalValue = 0;
        for(Holding h : holdings){
            currentTotalValue += h.calculateHoldingValue();
        }
        this.totalValue = currentTotalValue;
    }

//    public double calculateTotalProfit(){
//
//    }

    public int getPortfolioID() {
        return portfolioID;
    }

    public void setPortfolioID(int portfolioID) {
        this.portfolioID = portfolioID;
    }

    public double getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(double totalValue) {
        this.totalValue = totalValue;
    }

    public ArrayList<Holding> getHoldings() {
        return holdings;
    }

    public void setHoldings(ArrayList<Holding> holdings) {
        this.holdings = holdings;
    }

    public void addAssetToPortfolio(Asset asset, double quantity){
        for(Holding h : holdings){
            if(h.getAsset().getSymbol().equalsIgnoreCase(asset.getSymbol())){
                double oldTotalCost = h.getQuantity() * h.getPurchasePrice();
                double newTotalCost = quantity * asset.getCurrentPrice();
                double combinedQuantity = h.getQuantity() + quantity;

                h.setQuantity(combinedQuantity);
                h.setPurchasePrice((oldTotalCost + newTotalCost) / combinedQuantity);

                return;
            }
        }

        holdings.add(new Holding(asset, quantity, asset.getCurrentPrice()));
    }

    public void removeAssetFromPortfolio(String symbol, double quantity) {

        for (int i = 0; i < holdings.size(); i++) {

            Holding h = holdings.get(i);

            if (h.getAsset().getSymbol().equalsIgnoreCase(symbol)) {

                if (h.getQuantity() > quantity) {
                    h.setQuantity(h.getQuantity() - quantity);
                }
                else if (h.getQuantity() == quantity) {
                    holdings.remove(i);
                }
                else {
                    System.out.println("Portfolio error: insufficient quantity!");
                }

                updateHoldings();
                return;
            }
        }

        System.out.println("Asset not found in portfolio!");
    }

    public double calculateTotalProfit(){
        double grandTotalProfit = 0.0;
        for (Holding h : holdings){
            grandTotalProfit += h.calculateHoldingProfit();
        }
        return grandTotalProfit;



    }
}
