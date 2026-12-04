package com.pluralsight;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    public static void saveReceipt(Order order) {

        File folder = new File("receipts");

        if (!folder.exists()) {
            folder.mkdir();
        }

        String fileName =
                "receipts/"
                        + LocalDateTime.now().format(
                        DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"))
                        + ".txt";

        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write("=================================\n");
            writer.write("         PIZZA-LICIOUS\n");
            writer.write("=================================\n");

            writer.write("Date: ");

            writer.write(
                    LocalDateTime.now().format(
                            DateTimeFormatter.ofPattern(
                                    "MM/dd/yyyy hh:mm a"))
            );

            writer.write("\n\n");

            writer.write(order.toString());

            writer.write("\n\n");
            writer.write("=================================\n");
            writer.write("THANK YOU FOR YOUR ORDER!\n");
            writer.write("=================================\n");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}