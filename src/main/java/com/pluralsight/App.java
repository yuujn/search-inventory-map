package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;

public class App {
    static HashMap<String, Product> inventory = new HashMap<>();
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            loadInventory();
        } catch (IOException e) {
            System.out.println("Failed to load inventory.");
            throw new RuntimeException(e);
        }

        System.out.print("What item name are you interested in? ");
        String name = scan.nextLine();

        Product matchedProduct = inventory.get(name.trim().toLowerCase());
        if (matchedProduct == null) {
            System.out.println("We don't carry that product.");
            return;
        }

        System.out.printf("We carry %s and the price is $%.2f",
                matchedProduct.getName(), matchedProduct.getPrice()
        );
    }

    static void loadInventory() throws IOException {
        String[] fieldMap = {"id", "product name", "price"};

        FileReader fileReader = new FileReader("inventory.csv");
        BufferedReader bufReader = new BufferedReader(fileReader);

        String line;
        while ((line = bufReader.readLine()) != null) {
            Product product = Product.fromCSVRow(fieldMap, line.split("\\|"));
            inventory.put(product.getName().toLowerCase(), product);
        }
    }
}
