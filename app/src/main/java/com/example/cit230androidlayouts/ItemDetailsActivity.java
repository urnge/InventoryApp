package com.example.cit230androidlayouts;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cit230androidlayouts.inventorymanagement.Inventory;
import com.example.cit230androidlayouts.inventorymanagement.Product;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/*
    Name: Jeremiah Dela Rosa
    Due Date:
    Assignment: Android Layouts
    Description: Item details screen for simple inventory app.
 */
public class ItemDetailsActivity extends AppCompatActivity {

    // create an Inventory field
    private Inventory inventory;

    protected void onCreate(Bundle savedInstanceState) {
        // connect to xml
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_details);

        // initialize the inventory
        InventoryApp app = (InventoryApp) getApplication();
        inventory = app.getInventory();

        // initialize search product button and EditText
        Button btnSearchProduct = findViewById(R.id.btnSearchProduct);
        EditText etSearchProduct = findViewById(R.id.etSearchProduct);

        // lambda for search product button
        btnSearchProduct.setOnClickListener(v -> {
            // get the product name from the EditText
            String productName = etSearchProduct.getText().toString().trim();

            // check if the input is empty
            if (productName.isEmpty()) {
                // display an error message
                Toast.makeText(this, "Please enter a product name", Toast.LENGTH_SHORT).show();
                // stop further execution
                return;
            }

            // check if the product is in the inventory
            if (inventory.findProductIndexByName(productName) != -1) {
                // if it exists, create and show the dialog
                ProductDetailsDialog dialog = ProductDetailsDialog.newInstance(productName); // pass in the product name
                dialog.show(getSupportFragmentManager(), "ProductDetailsDialog_Edit");
            } else {
                // if it does not exist, show Toast message
                Toast.makeText(this, "Product not found. Check spelling and try again.", Toast.LENGTH_SHORT).show();
            }
        });

        // lambda for add product button
        Button btnAddProduct = findViewById(R.id.btnAddProduct);
        btnAddProduct.setOnClickListener(v -> {
            // create and show the dialog
            ProductDetailsDialog dialog = ProductDetailsDialog.newInstance(); // no arguments for add mode
            dialog.show(getSupportFragmentManager(), "ProductDetailsDialog_Add");
        });

        // lambda for floating action button info dialog
        FloatingActionButton fabDetailsHelp = findViewById(R.id.fabDetailsHelp);
        fabDetailsHelp.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Info")
                    .setMessage("- Search: Type the name of a product, then press the 'Search' button. This will open a screen" +
                            " that presents you with the option to edit the attributes of the product, or to delete the product.\n\n" +
                            "- Add: Tap the 'Add' button to open a screen that will allow you to enter the details for a new product, then" +
                            " add it to the inventory.")
                    .setPositiveButton("OK", null) // null listener dismisses the dialog
                    .show();
        });

        // lambda for back button
        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> {
            finish();
        });
    }
}
