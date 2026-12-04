package com.pluralsight;

import java.math.BigDecimal;

public abstract class Topping {

    protected String name;

    public Topping(String name) {
        this.name = name;
    }

    public abstract BigDecimal getPrice(String size);

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}
