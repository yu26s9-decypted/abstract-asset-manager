package com.pluralsight.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Retirement extends Asset {
    long yearVested;
    double interestRate = 0.06;

    public Retirement(String description, String dateAccquired, double originalCost) {
        super(description, dateAccquired, originalCost);
    }

    public double calculateValue(){
        return originalCost * Math.pow(1 + interestRate, getYearVested());
    }

    public void setYearVested(long yearVested) {
        this.yearVested = yearVested;
    }

    public long getYearVested() {
        LocalDate start = LocalDate.parse(dateAccquired);
        LocalDate now = LocalDate.now();
        return ChronoUnit.YEARS.between(start, now);
    }


    public double getValue(){
       return calculateValue();
    }
}
