package com.example.multiassettradingsimulator.logic;

import com.example.multiassettradingsimulator.models.Asset;

import java.util.ArrayList;

public class Market {

    private ArrayList<Asset> availableAssets;
    private boolean marketStatus;

    public Market(){
        availableAssets = new ArrayList<Asset>();
        marketStatus = true;
    }

    public void updateMarket(){
        for(Asset asset : availableAssets){
            asset.fluctuatePrice();
        }
    }

    public Asset searchAsset(String symbol){
            for(Asset asset : availableAssets){
                if(asset.getSymbol().equalsIgnoreCase(symbol)){
                    return asset;
                }
            }
            return null;
    }

    public void addAssetToMarket(Asset newAsset){
            availableAssets.add(newAsset);
    }

    public boolean removeAssetFromMarket(String symbol){
            for(int i = 0; i < availableAssets.size(); i++){
                if(availableAssets.get(i).getSymbol().equalsIgnoreCase(symbol)){
                    availableAssets.remove(availableAssets.get(i));
                    return true;
                }
            }
            return false;
    }

    public void printMarketToScreen(){
        for(Asset asset : availableAssets){
            asset.displayAssetInfo();
        }
        System.out.println("\n\n");
    }

    public ArrayList<Asset> getAvailableAssets() {
        return availableAssets;
    }

    public void setAvailableAssets(ArrayList<Asset> availableAssets) {
        this.availableAssets = availableAssets;
    }

    public boolean isMarketStatus() {
        return marketStatus;
    }

    public void setMarketStatus(boolean marketStatus) {
        this.marketStatus = marketStatus;
    }
}
