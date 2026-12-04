package com.pluralsight;

import java.math.BigDecimal;

public class Cheese extends Topping {

    private boolean extra;

    public Cheese(String name, boolean extra) {
        super(name);
        this.extra = extra;
    }

    public boolean isExtra() {
        return extra;
    }

    @Override
    public BigDecimal getPrice(String size) {

        BigDecimal price;

        switch (size.toLowerCase()) {

            case "small":
                price = new BigDecimal("0.75");
                if (extra) {
                    price = price.add(new BigDecimal("0.30"));
                }
                break;

            case "medium":
                price = new BigDecimal("1.50");
                if (extra) {
                    price = price.add(new BigDecimal("0.60"));
                }
                break;

            case "large":
                price = new BigDecimal("2.25");
                if (extra) {
                    price = price.add(new BigDecimal("0.90"));
                }
                break;

            default:
                price = BigDecimal.ZERO;
        }

        return price;
    }

    @Override
    public String toString() {

        if (extra) {
            return name + " (Extra Cheese)";
        }

        return name;
    }
}