package com.pluralsight;

import java.util.Scanner;

public class UserInterface {

    private Order order;
    private Scanner scanner;

    public UserInterface() {
        order = new Order();
        scanner = new Scanner(System.in);
    }

    public void displayHomeScreen() {

        boolean exit = false;

        while (!exit) {

            System.out.println("\n=== PIZZA-LICIOUS ===");
            System.out.println("1) New Order");
            System.out.println("0) Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    order = new Order();
                    displayOrderScreen();
                    break;

                case 0:
                    exit = true;
                    System.out.println("Thank you for visiting PIZZA-LICIOUS!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    public void displayOrderScreen() {

        boolean done = false;

        while (!done) {

            System.out.println("\n=== ORDER SCREEN ===");
            System.out.println("1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addPizza();
                    break;

                case 2:
                    addDrink();
                    break;

                case 3:
                    addGarlicKnots();
                    break;

                case 4:
                    checkout();
                    done = true;
                    break;

                case 0:
                    cancelOrder();
                    done = true;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    public void addPizza() {

        System.out.println("\n=== PIZZA MENU ===");
        System.out.println("1) Build Your Own");
        System.out.println("2) Margherita Pizza");
        System.out.println("3) Veggie Pizza");

        int pizzaChoice = scanner.nextInt();
        scanner.nextLine();

        if (pizzaChoice == 2) {

            Pizza pizza = new MargheritaPizza();

            order.addItem(pizza);

            System.out.println("Margherita Pizza Added!");
            System.out.println("Price: $" + pizza.getPrice());

            return;
        }

        if (pizzaChoice == 3) {

            Pizza pizza = new VeggiePizza();

            order.addItem(pizza);

            System.out.println("Veggie Pizza Added!");
            System.out.println("Price: $" + pizza.getPrice());

            return;
        }

        System.out.println("\nSelect Pizza Size");
        System.out.println("1) Small");
        System.out.println("2) Medium");
        System.out.println("3) Large");

        int sizeChoice = scanner.nextInt();
        scanner.nextLine();

        String size = switch (sizeChoice) {
            case 1 -> "small";
            case 2 -> "medium";
            case 3 -> "large";
            default -> "medium";
        };

        System.out.println("Enter Crust Type");
        System.out.println("(thin, regular, thick, cauliflower)");

        String crust = scanner.nextLine();

        System.out.print("Stuffed Crust (y/n): ");
        boolean stuffedCrust =
                scanner.nextLine().equalsIgnoreCase("y");

        Pizza pizza =
                new Pizza(size, crust, stuffedCrust);

        boolean adding = true;

        while (adding) {

            System.out.println("\n1) Add Meat");
            System.out.println("2) Add Cheese");
            System.out.println("3) Add Regular Topping");
            System.out.println("4) Add Sauce");
            System.out.println("0) Finish Pizza");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Meat Name: ");
                    String meatName =
                            scanner.nextLine();

                    System.out.print("Extra Meat? (y/n): ");

                    boolean extraMeat =
                            scanner.nextLine()
                                    .equalsIgnoreCase("y");

                    pizza.addTopping(
                            new Meat(meatName, extraMeat));

                    break;

                case 2:

                    System.out.print("Cheese Name: ");
                    String cheeseName =
                            scanner.nextLine();

                    System.out.print("Extra Cheese? (y/n): ");

                    boolean extraCheese =
                            scanner.nextLine()
                                    .equalsIgnoreCase("y");

                    pizza.addTopping(
                            new Cheese(
                                    cheeseName,
                                    extraCheese));

                    break;

                case 3:

                    System.out.print("Regular Topping: ");
                    String topping =
                            scanner.nextLine();

                    pizza.addTopping(
                            new RegularTopping(topping));

                    break;

                case 4:

                    System.out.print("Sauce: ");
                    String sauce =
                            scanner.nextLine();

                    pizza.addTopping(
                            new Sauce(sauce));

                    break;

                case 0:

                    adding = false;
                    break;

                default:

                    System.out.println("Invalid choice.");
            }
        }

        order.addItem(pizza);

        System.out.println();
        System.out.println("Pizza Added!");
        System.out.println("Price: $" + pizza.getPrice());
    }

    public void addDrink() {

        System.out.println("\n=== ADD DRINK ===");

        System.out.println("1) Small");
        System.out.println("2) Medium");
        System.out.println("3) Large");

        int sizeChoice = scanner.nextInt();
        scanner.nextLine();

        String size = switch (sizeChoice) {
            case 1 -> "small";
            case 2 -> "medium";
            case 3 -> "large";
            default -> "medium";
        };

        System.out.print("Flavor: ");
        String flavor = scanner.nextLine();

        Drink drink =
                new Drink(size, flavor);

        order.addItem(drink);

        System.out.println("Drink Added!");
    }

    public void addGarlicKnots() {

        GarlicKnots garlicKnots =
                new GarlicKnots();

        order.addItem(garlicKnots);

        System.out.println("Garlic Knots Added!");
    }

    public void checkout() {

        if (order.isEmpty()) {

            System.out.println("Order is empty.");
            return;
        }

        System.out.println();
        System.out.println("=================================");
        System.out.println("           CHECKOUT");
        System.out.println("=================================");

        System.out.println(order);

        System.out.println();
        System.out.println("1) Confirm Order");
        System.out.println("0) Cancel");

        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {

            ReceiptWriter.saveReceipt(order);

            System.out.println("Receipt Saved!");
            System.out.println("Order Complete!");

            order = new Order();

        } else {

            System.out.println("Checkout Cancelled.");
        }
    }

    public void cancelOrder() {

        order = new Order();

        System.out.println("Order Cancelled.");
    }
}