/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.cit230androidlayouts.inventorymanagement;

import java.util.ArrayList;

/*
    Name: Jeremiah Dela Rosa
    Date:
    Assignment: Android Layouts
    Description: Class that defines Inventory object, which holds a list of Product objects.
 */
public class Inventory {

    // creating an ArrayList to hold Product objects
    private ArrayList<Product> products = new ArrayList<>();

    // method that adds a Product object to the products ArrayList
    public void addProduct(Product product) {
        products.add(product);
    }

    // method that updates the quantity of Product in stock
    public void updateStock(String name, int newQuantity) {
        int productIndex = findProductIndexByName(name);

        // if the product was found, update quantity
        if (productIndex != -1) {
            products.get(productIndex).setQuantityInStock(newQuantity);
        } // NOTE: no "not found" message
    }

    // method that removes a Product from the list
    public void removeProduct(String name) {
        int productIndex = findProductIndexByName(name);

        // if the product was found, remove it
        if (productIndex != -1) {
            products.remove(productIndex);
        } // NOTE: no "not found" message
    }

    // method that searches the list for a product with a given name
    // and returns index if found, or -1 if not found
    public int findProductIndexByName(String name) {
        // iterate through products to check if there is a product 
        // with the given name
        for (int i = 0; i <= products.size() - 1; i++) {
            // if the product is found, return true
            if (products.get(i).getName().equalsIgnoreCase(name)) {
                return i;
            }
        }

        // if product was not found, return false
        return -1;
    }
    
    // method that returns the product list
    public ArrayList<Product> getProductList() {
        return products;
    }

    // method that returns a product using a string representing the product name
    public Product getProductByName(String string) {
        // create a product return variable
        Product product;

        // get the index of the product
        int productIndex = findProductIndexByName(string);

        // if the product was found, return the product
        if (productIndex != -1) {
            product = products.get(productIndex);
        } else {
            product = null;
        }

        return product;
    }

    // method that replaces a product at a given index with a new product
    public void replaceProduct(int index, Product newProduct) {
        products.set(index, newProduct);
    }
}
