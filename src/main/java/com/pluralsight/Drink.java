package com.pluralsight;

import java.math.BigDecimal;

public class Drink extends OrderItem {

    private String size;
    private String flavor;

    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    @Override
    public BigDecimal getPrice() {
        return BigDecimal.ZERO;
    }
}