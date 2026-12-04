package com.pluralsight;

public class MargheritaPizza extends Pizza {

    public MargheritaPizza() {

        super("medium", "regular", false);

        addTopping(new Cheese("Mozzarella", false));
        addTopping(new RegularTopping("Tomatoes"));
        addTopping(new RegularTopping("Basil"));
        addTopping(new Sauce("Marinara"));
        addTopping(new Sauce("Olive Oil"));
    }
}
