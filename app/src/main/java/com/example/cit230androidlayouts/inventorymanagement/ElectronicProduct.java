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
 * Description: Class that defines ElectronicProduct object. Subclass of Product
 */
public class ElectronicProduct extends Product {
    // attribute
    private int warrantyPeriod; // warranty period in months
    
    // default constructor
    public ElectronicProduct() {
        super();
        warrantyPeriod = 6;
    }
    
    // getter for warrantyPeriod
    public int getWarrantyPeriod() {
        return this.warrantyPeriod;
    }
    // setter for warrantyPeriod
    public void setWarrantyPeriod(int warrantyPeriod) {
        this.warrantyPeriod = warrantyPeriod;
    }
    
    // overloaded constructor
    public ElectronicProduct(String name, double price, int quantityInStock, int warrantyPeriod) {
        super(name, price, quantityInStock);
        this.warrantyPeriod = warrantyPeriod;
    }

    // commented out: not used in android apps
//    // override print method displayProductInfo in Product class to display all info for this product
//    @Override
//    public void displayProductInfo() {
//        System.out.println("Product: " + getName() + ", Price: $" + getPrice() + ", Quantity: " + getQuantityInStock()
//        + ", Warranty Period (in months): " + warrantyPeriod);
//    }

    // commented out: not used in android apps
//    // method for creating an ElectronicProduct object with user input
//    public static ElectronicProduct createProduct(Scanner scanner) {
//        // declare variables
//        String productName = "";
//        double productPrice = 0;
//        int productQuantity = 0;
//        int productWarrantyPeriod = 0;
//
//        // get user input for product attributes
//        // input for productName
//        System.out.print("Enter the product name: ");
//        productName = scanner.nextLine();
//
//       // input for productPrice
//        productPrice = InputHelper.readDouble(scanner, "Enter the product price: ");
//
//        // input for productQuantity
//        productQuantity = InputHelper.readInt(scanner, "Enter the amount of product in stock (whole number): ");
//
//        // input for productWarrantyPeriod
//        productWarrantyPeriod = InputHelper.readInt(scanner, "Enter the product warranty period, in months: ");
//
//        // use the inputted value to create the object
//        ElectronicProduct newProduct = new ElectronicProduct(productName, productPrice, productQuantity, productWarrantyPeriod);
//
//        return newProduct;
//    }
}
