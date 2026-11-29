package com.pluralsight;

import java.math.BigDecimal;

public class Cheese extends Topping {

    private boolean extra;

    public Cheese(String name, boolean extra) {
        super(name);
        this.extra = extra;
    }

    @Override
    public BigDecimal getPrice(String size) {
        return BigDecimal.ZERO;
    }
}