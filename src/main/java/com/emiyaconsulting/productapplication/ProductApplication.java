package com.emiyaconsulting.productapplication;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.ArrayList;
import java.util.Scanner;

public class ProductApplication {
    private static final Logger LOG = LoggerFactory.getLogger(ProductApplication.class);
    
    private static final ArrayList<Product> products = new ArrayList<>();

    public static void main(String[] args) {
        LOG.info("Executing: command line runner");
        
        userInterface();
    }
    
    public static void userInterface() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the product database!");
        System.out.println("Would you like to look up a product ('l') or create a product ('c')?");
        String userChoice = input.next();

        if (userChoice.equalsIgnoreCase("c")) {
            createProduct();
        } else {
            searchProductByName();
        }
    }

    public static void searchProductByName() {
        Scanner input = new Scanner(System.in);

        System.out.println("*****Look up a product*****");
        System.out.println();

        System.out.println("Enter the product name:");
        String productName = input.nextLine();

        for (Product product: products) {
            if (product.getName().equalsIgnoreCase(productName.toLowerCase())) {
                System.out.println(product);
            } else {
                System.out.printf("There is no product with the name: %s", product.getName());
            }
        }
    }

    public static void createProduct() {
        Scanner input = new Scanner(System.in);

        System.out.println("*****Create a new product*****");
        System.out.println();

        System.out.println("Enter the product type, 'book' or 'software':");
        String productType = input.nextLine();
        System.out.println("Enter the product name:");
        String productName = input.nextLine();
        System.out.println("Enter the product description:");
        String productDescription = input.nextLine();
        System.out.println("Enter the product price:");
        double productPrice = input.nextDouble();

        if (productType.equalsIgnoreCase("book")) {
            System.out.println("Enter the product author:");
            String productAuthor = input.nextLine();

            Book newBook = new Book();
            newBook.setName(productName);
            newBook.setDescription(productDescription);
            newBook.setPrice(productPrice);
            newBook.setAuthor(productAuthor);
            products.add(newBook);
            userInterface();
        } else {
            System.out.println("Enter the product vendor:");
            String productVendor = input.nextLine();

            Software newSoftware = new Software();
            newSoftware.setName(productName);
            newSoftware.setDescription(productDescription);
            newSoftware.setPrice(productPrice);
            newSoftware.setVendor(productVendor);
            products.add(newSoftware);
            userInterface();
        }
    }
}
