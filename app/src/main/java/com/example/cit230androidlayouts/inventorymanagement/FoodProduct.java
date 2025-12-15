/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.cit230androidlayouts.inventorymanagement;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.InputMismatchException;

/*
 * Name: Jeremiah Dela Rosa
 * Date:
 * Assignment: Android Layouts
 * Description: Class that defines FoodProduct object. Subclass of Product.
 */
public class FoodProduct extends Product{
    // attribute
    private Calendar expiryDate;
    
    // default constructor
    public FoodProduct() {
        super();
        expiryDate = new GregorianCalendar(); // default to current date/time
    }
    
    // overloaded constructor
    public FoodProduct(String name, double price, int quantityInStock, GregorianCalendar expiryDate) {
        super(name, price, quantityInStock);
        this.expiryDate = expiryDate;
    }
    
    // getter for expiry date
    public Calendar getExpiryDate() {
        return this.expiryDate;
    }

    // method that returns the formatted date
    public String getFormattedExpiryDate() {
        return expiryDate.get(Calendar.MONTH) + "/" + expiryDate.get(Calendar.DAY_OF_MONTH) + "/" + expiryDate.get(Calendar.YEAR);
    }

    // method that sets the expiry date from three separate string values representing month, day, and year
    public void setExpiryDate(String month, String day, String year) {
        // create a calendar from the string values
        // Calendar month is 0-based, so subtract 1
        this.expiryDate = new GregorianCalendar(Integer.parseInt(year), Integer.parseInt(month) - 1, Integer.parseInt(day));
    }
}
