package com.pluralsight;

import java.math.BigDecimal;

public class RegularTopping extends Topping {

    public RegularTopping(String name) {
        super(name);
    }

    @Override
    public BigDecimal getPrice(String size) {
        return BigDecimal.ZERO;
    }

    @Override
    public String toString() {
        return name;
    }
}