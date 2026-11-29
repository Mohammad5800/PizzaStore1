package com.pluralsight;

import java.math.BigDecimal;

public class Meat extends Topping {

    private boolean extra;

    public Meat(String name, boolean extra) {
        super(name);
        this.extra = extra;
    }

    @Override
    public BigDecimal getPrice(String size) {
        return BigDecimal.ZERO;
    }
}