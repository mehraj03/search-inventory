package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

public class SearchInventory {
    public static void main(String[] args) {
        ArrayList<Product> inventory = getInventory();

        // sort the product by name beofre displaying
        inventory.sort(Comparator.comparing(Product::getName));
        // display the onventory
        System.out.println("==== store inventpry====");
        for (Product p : inventory) {
            System.out.printf("SKU: %-6d NAME: %-25s PRICE: $%.2f%n",
                    p.getSku(), p.getName(), p.getPrice());
        }
    }

    public static ArrayList<Product> getInventory() {
        ArrayList<Product> inventory = new ArrayList<>();

        String fileName = "src/main/resources/inventory.csv";
        try {
            FileReader reader = new FileReader(fileName);
            BufferedReader bufferedReader = new BufferedReader(reader);

            String line = bufferedReader.readLine();
            while (line !=null) {
                String[] tokens = line.split("\\|");
                int sku =Integer. parseInt(tokens[0]);
                String name = tokens[1];
                double price = Double.parseDouble(tokens[2]);

                Product product = new Product(sku, name, price);
                inventory.add(product);

                line = bufferedReader.readLine();

            }
            bufferedReader.close();
        } catch (FileNotFoundException e) {
            System.err.println("coudlnt find the file:" + fileName);
        }catch (IOException e) {
            System.err.println("IO Exception while reading the file.");
        }
        return inventory;
    }
}
