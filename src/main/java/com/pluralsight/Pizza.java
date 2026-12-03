package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pizza extends OrderItem {

    private String size;
    private String crust;
    private boolean stuffedCrust;
    private List<Topping> toppings;

    public Pizza(String size, String crust, boolean stuffedCrust) {
        this.size = size;
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;
        this.toppings = new ArrayList<>();
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    @Override
    public BigDecimal getPrice() {

        BigDecimal price;

        switch (size.toLowerCase()) {
            case "small":
                price = new BigDecimal("8.50");
                break;
            case "medium":
                price = new BigDecimal("12.00");
                break;
            case "large":
                price = new BigDecimal("16.50");
                break;
            default:
                price = BigDecimal.ZERO;
        }

        for (Topping topping : toppings) {
            price = price.add(topping.getPrice(size));
        }

        return price;
    }
}