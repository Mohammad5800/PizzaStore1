package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private List<OrderItem> items;

    public Order() {
        items = new ArrayList<>();
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public BigDecimal getTotal() {
        return BigDecimal.ZERO;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}