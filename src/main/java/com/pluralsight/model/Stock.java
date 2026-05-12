package com.pluralsight.model;

public class Stock extends Asset{
    String stockTicker;
    double numOfShare;
    double valuePerShare;

    public Stock(String description, String dateAcquired, double originalCost, String stockTicker,  double numOfShare, double valuePerShare) {
        super(description, dateAcquired, originalCost);
        this.stockTicker = stockTicker;
        this.numOfShare = numOfShare;
        this.valuePerShare = valuePerShare;
    }

    public String getStockTicker() {
        return stockTicker;
    }

    public void setStockTicker(String stockTicker) {
        this.stockTicker = stockTicker;
    }

    public double getValuePerShare() {
        return valuePerShare;
    }

    public void setValuePerShare(double valuePerShare) {
        this.valuePerShare = valuePerShare;
    }

    public double getNumOfShare() {
        return numOfShare;
    }

    public void setNumOfShare(double numOfShare) {
        this.numOfShare = numOfShare;
    }

    public double getValue(){
        return numOfShare * valuePerShare - originalCost;
    }
}

