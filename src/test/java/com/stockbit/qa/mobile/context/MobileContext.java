package com.stockbit.qa.mobile.context;

/**
 * Per-scenario state shared across Android step definitions via PicoContainer DI.
 */
public class MobileContext {

    private double capturedUnitPrice;
    private double capturedCartTotal;

    public double getCapturedUnitPrice() {
        return capturedUnitPrice;
    }

    public void setCapturedUnitPrice(double capturedUnitPrice) {
        this.capturedUnitPrice = capturedUnitPrice;
    }

    public double getCapturedCartTotal() {
        return capturedCartTotal;
    }

    public void setCapturedCartTotal(double capturedCartTotal) {
        this.capturedCartTotal = capturedCartTotal;
    }
}
