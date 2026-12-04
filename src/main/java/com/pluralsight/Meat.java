package com.pluralsight;

import java.math.BigDecimal;

public class Meat extends Topping {

    private boolean extra;

    public Meat(String name, boolean extra) {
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
                price = new BigDecimal("1.00");
                if (extra) {
                    price = price.add(new BigDecimal("0.50"));
                }
                break;

            case "medium":
                price = new BigDecimal("2.00");
                if (extra) {
                    price = price.add(new BigDecimal("1.00"));
                }
                break;

            case "large":
                price = new BigDecimal("3.00");
                if (extra) {
                    price = price.add(new BigDecimal("1.50"));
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
            return name + " (Extra Meat)";
        }

        return name;
    }
}