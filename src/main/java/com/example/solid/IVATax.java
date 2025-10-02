package com.example.solid;

public class IVATax implements TaxPolicy {
    private final double rate;
    public IVATax() { this(0.13); }
    public IVATax(double rate) { this.rate = rate; }
    @Override public double apply(double baseAmount) { return baseAmount * rate; }
}

class ISRTax implements TaxPolicy {
    private final double rate;
    public ISRTax() { this(0.25); }
    public ISRTax(double rate) { this.rate = rate; }
    @Override public double apply(double baseAmount) { return baseAmount * rate; }
}
