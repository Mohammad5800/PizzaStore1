package com.pluralsight;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    public static void saveReceipt(Order order) {
        String fileName = "receipts/" +
        LocalDateTime.now().format(
                        DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"))
                        + ".txt";

       try (FileWriter writer = new FileWriter(fileName)){
            writer.write("PIZZA-licious Receipt\n");
            writer.write("--------------------\n");
            writer.write(order.toString());
            writer.write("Total: $" + order.getTotal() + "\n");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}