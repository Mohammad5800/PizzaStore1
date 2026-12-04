package com.pluralsight;

public class VeggiePizza extends Pizza {

    public VeggiePizza() {

        super("small", "regular", false);

        addTopping(new RegularTopping("Bell Peppers"));
        addTopping(new RegularTopping("Spinach"));
        addTopping(new RegularTopping("Olives"));
        addTopping(new RegularTopping("Onions"));
        addTopping(new Sauce("Marinara"));
        addTopping(new Cheese("Mozzarella", false));
    }
}