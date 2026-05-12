package com.pluralsight.model;

public class Cash extends Asset{

    public Cash(String description, String dateAccquired, double originalCost) {
        super(description, dateAccquired, originalCost);
    }

    public double getValue(){
        return originalCost;
    }


}
