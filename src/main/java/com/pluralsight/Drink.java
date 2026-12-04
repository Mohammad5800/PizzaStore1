package com.pluralsight;

import java.math.BigDecimal;

public class Drink extends OrderItem {

    private String size;
    private String flavor;

    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public String getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    public String getSummary() {
        return size + " " + flavor;
    }

    @Override
    public BigDecimal getPrice() {

        switch (size.toLowerCase()) {

            case "small":
                return new BigDecimal("2.00");

            case "medium":
                return new BigDecimal("2.50");

            case "large":
                return new BigDecimal("3.00");

            default:
                return BigDecimal.ZERO;
        }
    }

    @Override
    public String toString() {

        return "DRINK\n"
                + "Size: " + size + "\n"
                + "Flavor: " + flavor + "\n"
                + "Price: $" + getPrice() + "\n";
    }
}