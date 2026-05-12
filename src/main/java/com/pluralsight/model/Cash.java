package com.pluralsight.model;

public class Cash extends Asset{
    double stashedCash;

    public Cash( String description, double stashedCash) {
        super(description);
        this.stashedCash = stashedCash;
    }

    public double getStashedCash() {
        return stashedCash;
    }

    public void setStashedCash(double stashedCash) {
        this.stashedCash = stashedCash;
    }


    public double getValue(){
        return stashedCash;
    }


}
