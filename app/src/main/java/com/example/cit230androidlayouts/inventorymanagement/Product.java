/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.cit230androidlayouts.inventorymanagement;

import java.util.InputMismatchException;

/*
 * Name: Jeremiah Dela Rosa
 * Date:
 * Assignment: Android Layouts
 * Description: Class that defines the Product object
 */
public class Product {

    // initialize attributes
    private String name;
    private double price;
    private int quantityInStock;

    // default constructor
    public Product() {
        name = "Default Product";
        price = 0;
        quantityInStock = 0;
    }

    // overloaded constructor
    public Product(String name, double price, int quantityInStock) {
        this.name = name;
        this.price = price;
        this.quantityInStock = quantityInStock;
    }

    // commented out: not used in android app
//    // method that prints product info
//    public void displayProductInfo() {
//        System.out.println("Product: " + name + ", Price: $" + price + ", Quantity: " + quantityInStock);
//    }

    // getters and setters
    public String getName() {
        return name;
    }

    public void setName(String newName) {
        this.name = newName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double newPrice) {
        this.price = newPrice;
    }

    public int getQuantityInStock() {
        return quantityInStock;
    }

    public void setQuantityInStock(int newQuantityInStock) {
        this.quantityInStock = newQuantityInStock;
    }

    // commented out: not used in android app
//    // method for creating products with user input
//    public static Product createProduct(Scanner scanner) {
//        // declare variables
//        String productName = "";
//        double productPrice = 0;
//        int productQuantity = 0;
//
//        // get user input for product attributes
//        // input for productName
//        System.out.print("Enter the product name: ");
//        productName = scanner.nextLine();
//
//        // input for productPrice
//        productPrice = InputHelper.readDouble(scanner, "Enter the product price: ");
//
//        // input for productQuantity
//        productQuantity = InputHelper.readInt(scanner, "Enter the amount of product in stock (whole number): ");
//
//        // use the inputted value to create the object
//        Product newProduct = new Product(productName, productPrice, productQuantity);
//
//        return newProduct;
//    }
}
