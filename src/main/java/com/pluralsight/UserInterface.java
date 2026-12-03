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

            System.out.println("\n=== Pizza Store ===");
            System.out.println("1) New Order");
            System.out.println("0) Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                displayOrderScreen();
            } else if (choice == 0) {
                exit = true;
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }

    public void displayOrderScreen() {

        boolean done = false;

        while (!done) {

            System.out.println("\n=== Order Screen ===");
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

        System.out.println("\n--- Build Your Pizza ---");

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

        System.out.print("Crust type: ");
        String crust = scanner.nextLine();

        System.out.print("Stuffed crust? (y/n): ");
        boolean stuffedCrust =
                scanner.nextLine().equalsIgnoreCase("y");

        Pizza pizza = new Pizza(size, crust, stuffedCrust);

        boolean adding = true;

        while (adding) {

            System.out.println("\n1) Meat");
            System.out.println("2) Cheese");
            System.out.println("3) Regular Topping");
            System.out.println("4) Sauce");
            System.out.println("0) Done");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Meat name: ");
                    String meatName = scanner.nextLine();

                    System.out.print("Extra meat? (y/n): ");
                    boolean extraMeat =
                            scanner.nextLine().equalsIgnoreCase("y");

                    pizza.addTopping(new Meat(meatName, extraMeat));
                    break;

                case 2:
                    System.out.print("Cheese name: ");
                    String cheeseName = scanner.nextLine();

                    System.out.print("Extra cheese? (y/n): ");
                    boolean extraCheese =
                            scanner.nextLine().equalsIgnoreCase("y");

                    pizza.addTopping(new Cheese(cheeseName, extraCheese));
                    break;

                case 3:
                    System.out.print("Regular topping name: ");
                    String topping = scanner.nextLine();

                    pizza.addTopping(new RegularTopping(topping));
                    break;

                case 4:
                    System.out.print("Sauce name: ");
                    String sauce = scanner.nextLine();

                    pizza.addTopping(new Sauce(sauce));
                    break;

                case 0:
                    adding = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        order.addItem(pizza);

        System.out.println("Pizza added!");
        System.out.println("Price: $" + pizza.getPrice());
    }

    public void addDrink() {

        System.out.println("\n--- Add Drink ---");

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

        Drink drink = new Drink(size, flavor);

        order.addItem(drink);

        System.out.println("Added: " + drink.getSummary());
    }

    public void addGarlicKnots() {

        GarlicKnots garlicKnots = new GarlicKnots();

        order.addItem(garlicKnots);

        System.out.println("Garlic Knots added!");
    }


    public void checkout() {

        if (order.isEmpty()) {
            System.out.println("Order is empty.");
            return;
        }

        System.out.println("\n=== CHECKOUT ===");
        System.out.println("Total: $" + order.getTotal());

        ReceiptWriter writer = new ReceiptWriter();
        writer.saveReceipt(order);

        System.out.println("Receipt saved.");

        order = new Order();
    }

    public void cancelOrder() {

        order = new Order();

        System.out.println("Order cancelled.");
    }
}