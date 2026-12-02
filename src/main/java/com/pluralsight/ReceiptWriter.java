package com.pluralsight;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    public void saveReceipt(Order order) {

        try {

            String fileName =
                    LocalDateTime.now().format(
                            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"))
                            + ".txt";

            FileWriter writer = new FileWriter("receipts/" + fileName);

            writer.write("PIZZA-licious Receipt\n");
            writer.write("--------------------\n");
            writer.write("Total: $" + order.getTotal() + "\n");

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving receipt.");
        }

    }
}