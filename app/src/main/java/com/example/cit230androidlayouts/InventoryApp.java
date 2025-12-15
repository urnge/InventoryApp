package com.example.cit230androidlayouts;



import android.app.Application;

import com.example.cit230androidlayouts.inventorymanagement.Inventory;

/*
    Name: Jeremiah Dela Rosa
    Due Date:
    Assignment: Android Layouts
    Description: Class that will be used to create an instance of the inventory that can be
    shared to other classes throughout the application.
 */

public class InventoryApp extends Application {

    private Inventory inventory; // creating the global inventory object

    @Override
    public void onCreate() {
        super.onCreate();
        inventory = new Inventory(); // creating the inventory object
    }

    // method that returns the inventory object
    public Inventory getInventory() {
        return inventory;
    }
}
