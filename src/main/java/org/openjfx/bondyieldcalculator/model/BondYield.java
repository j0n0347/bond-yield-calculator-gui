package org.openjfx.bondyieldcalculator.model;

import org.openjfx.bondyieldcalculator.exceptions.BondException;
import org.openjfx.bondyieldcalculator.exceptions.InvalidCouponRateException;
import org.openjfx.bondyieldcalculator.exceptions.InvalidFaceValueException;
import org.openjfx.bondyieldcalculator.exceptions.InvalidYearsToMaturityException;

public class BondYield {
    private final double faceValue;
    private final double annualCoupon;
    private final double couponRate;      // couponRate = annualCoupon / faceValue

    private double currentPrice;
    private double yearsToMaturity;


    /**
     *
     * @param faceValue the initial price of the bond
     * @param annualCoupon yearly interest on bond
     * @param yearsToMaturity years till bond is paid off
     * @throws IllegalArgumentException if any parameter is negative
     */
    public BondYield(double faceValue, double annualCoupon, double yearsToMaturity) throws BondException {
        if (faceValue <= 0) throw new InvalidFaceValueException("face value invalid");
        if (annualCoupon <= 0) throw new InvalidCouponRateException("Annual coupon rate invalid");
        if (yearsToMaturity<= 0) throw new InvalidYearsToMaturityException("invalid maturity");

        this.faceValue = faceValue;
        this.annualCoupon = annualCoupon;
        this.couponRate = annualCoupon / faceValue;
        this.currentPrice = faceValue; // default initial price
        this.yearsToMaturity = yearsToMaturity;
    }

    public double getCurrentYield() {
        return annualCoupon / currentPrice;
    }

    public double getYieldToMaturity() {
        return (annualCoupon + (faceValue - currentPrice) / yearsToMaturity)
                / ((faceValue + currentPrice) / 2);
    }

    /**
     *
     * @param price the price of the bond
     * @throws IllegalArgumentException if price is negative
     */
    public void setCurrentPrice(double price) {
        if (price <= 0) throw new IllegalArgumentException("Price must be positive");
        this.currentPrice = price;
    }

    /**
     *
     * @param years sets the bond maturity
     * @throws IllegalArgumentException if price is negative
     */
    public void setYearsToMaturity(double years) {
        if (years <= 0) throw new IllegalArgumentException("Years must be positive");
        this.yearsToMaturity = years;
    }

    public double getCurrentPrice() { return currentPrice; }
    public double getFaceValue() { return faceValue; }
    public double getAnnualCoupon() { return annualCoupon; }
    public double getCouponRate() { return couponRate; }
    public double getYearsToMaturityValue() { return yearsToMaturity; }

    @Override
    public String toString() {
        return "BondYield{" +
                "faceValue=" + faceValue +
                ", annualCoupon=" + annualCoupon +
                ", couponRate=" + couponRate +
                ", currentPrice=" + currentPrice +
                ", yearsToMaturity=" + yearsToMaturity +
                '}';
    }
}
