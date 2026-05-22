package com.example.multiassettradingsimulator.users;

import com.example.multiassettradingsimulator.logic.Holding;
import com.example.multiassettradingsimulator.logic.Portfolio;
import com.example.multiassettradingsimulator.models.Asset;

public class Trader extends User {

        private double cashBalance;
        private Portfolio portfolio;

        public Trader(String userID, String userName){

            super(userID, userName);
            this. cashBalance = 0.0;
            portfolio = new Portfolio();

        }

        public void viewPortfolio(){

            System.out.println("-----Portfolio Info-------");
            System.out.println("TraderUserName: " + getUserName() + " || TraderID: " + getUserID());
            System.out.println("Trader Cash Balance: " + getCashBalance());
            portfolio.updateHoldings();
            System.out.println("Total Value of the Portfolio: " + portfolio.getTotalValue());
            System.out.println("--------------------------");

        }

        public void depositCash(double amount){
            if (amount > 0) {
                this.cashBalance += amount;
            }
            else {
                System.out.println("Enter a Valid Value!!");
            }
        }

        public void withdrawCash(double amount){
            if (amount > 0 && amount <= cashBalance) {
                this.cashBalance -= amount;
            }
            else {
                System.out.println("Insufficient funds for withdrawal!!");
            }
        }

        public void buyAsset(Asset asset, double quantity){
            double cost = asset.getCurrentPrice() * quantity;
            if(getCashBalance() >= cost){
                portfolio.addAssetToPortfolio(asset,quantity);
                setCashBalance(getCashBalance() - cost);
                System.out.println("Bought Asset " + asset.getSymbol() + " || of quantity " + quantity);
            }
            else{
                System.out.println("Not Enough cash Available");
            }
        }


        public double checkBalance(){
            return getCashBalance();
        }

        public double getCashBalance() {
            return cashBalance;
        }

        public void setCashBalance(double cashBalance) {
            this.cashBalance = cashBalance;
        }

        public Portfolio getPortfolio() {
            return portfolio;
        }

        public void setPortfolio(Portfolio portfolio) {
            this.portfolio = portfolio;
        }

    public void sellAsset(String symbol, double quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        for (Holding h : portfolio.getHoldings()) {

            if (h.getAsset().getSymbol().equalsIgnoreCase(symbol)) {

                if (h.getQuantity() >= quantity) {

                    double revenue = h.getAsset().getCurrentPrice() * quantity;

                    portfolio.removeAssetFromPortfolio(symbol, quantity);

                    setCashBalance(getCashBalance() + revenue);

                    System.out.println("Sold Asset " + symbol +
                            " || Quantity: " + quantity);

                    return;
                }
                else {
                    System.out.println("Not enough quantity to sell!");
                    return;
                }
            }
        }

        System.out.println("Asset not found in portfolio!");
    }

}
