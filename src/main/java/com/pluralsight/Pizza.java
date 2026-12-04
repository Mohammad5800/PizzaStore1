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

    public String getSize() {
        return size;
    }

    public String getCrust() {
        return crust;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public List<Topping> getToppings() {
        return toppings;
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

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("PIZZA\n");
        sb.append("Size: ").append(size).append("\n");
        sb.append("Crust: ").append(crust).append("\n");
        sb.append("Stuffed Crust: ")
                .append(stuffedCrust ? "Yes" : "No")
                .append("\n");

        sb.append("Toppings:\n");

        for (Topping topping : toppings) {
            sb.append("- ")
                    .append(topping.getName())
                    .append("\n");
        }

        sb.append("Price: $")
                .append(getPrice())
                .append("\n");

        return sb.toString();
    }
}