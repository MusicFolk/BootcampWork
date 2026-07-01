package org.example.model;

public class NoDiscount extends Discount {
    public NoDiscount() {
        super("NONE");
    }
    @Override
    public double apply(double originalAmount) {
        // not sure on what to do if I need to implement a method that seemingly should do nothing
        return originalAmount;
    }
}
