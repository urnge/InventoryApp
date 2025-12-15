package com.example.cit230androidlayouts;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cit230androidlayouts.inventorymanagement.ElectronicProduct;
import com.example.cit230androidlayouts.inventorymanagement.FoodProduct;
import com.example.cit230androidlayouts.inventorymanagement.Inventory;
import com.example.cit230androidlayouts.inventorymanagement.Product;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.logging.Level;
import java.util.logging.Logger;

/*
    Name: Jeremiah Dela Rosa
    Due Date:
    Assignment: Android Layouts
    Description: Screen that will display a list of products. Includes methods for importing and exporting inventory.
 */
public class ItemListActivity extends AppCompatActivity {

    // create an adapter for the recyclerview
    private ProductsAdapter adapter;

    // create an ActivityResultLauncher to handle file imports
    private ActivityResultLauncher<Intent> importCsvLauncher;

    // create an ActivityResultLauncher to handle file exports
    private ActivityResultLauncher<Intent> exportCsvLauncher;

    // create an Inventory field
    private Inventory inventory;

    protected void onCreate(Bundle savedInstanceState) {
        // connect to xml
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_list);

        // use the InventoryApp class to initialize the inventory
        InventoryApp app = (InventoryApp) getApplication();
        inventory = app.getInventory();

        // button that goes to the next screen
        Button btn_toItemDetails = findViewById(R.id.btnToItemDetails);
        // lambda to go to next screen
        btn_toItemDetails.setOnClickListener(v -> {
            Intent intent = new Intent(ItemListActivity.this, ItemDetailsActivity.class);
            startActivity(intent);
        });

        // lookup the recyclerview in activity layout
        RecyclerView rvProducts = findViewById(R.id.rvProducts);

        // assign the adapter passing in the global inventory list
        adapter = new ProductsAdapter(inventory.getProductList());
        // attach the adapter to the recyclerview to populate items
        rvProducts.setAdapter(adapter);
        // set layout manager to position the items
        rvProducts.setLayoutManager(new LinearLayoutManager(this));

        // initialize import launcher
        importCsvLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    // if the result code is OK, import the CSV file
                    if (result.getResultCode() == Activity.RESULT_OK) {
                        // get the data from the intent
                        Intent data = result.getData();
                        // if the data is not null, handle the import
                        if (data != null) {
                            // create uri
                            Uri uri = data.getData();
                            // use the uri to import the csv file
                            handleProductImport(uri);
                        }
                    }
                });

        // initialize export launcher
        exportCsvLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    // if the result code is OK, export the CSV file
                    if (result.getResultCode() == Activity.RESULT_OK) {
                        // get the data from the intent
                        Intent data = result.getData();
                        // if the data is not null, handle the export
                        if (data != null) {
                            // create uri
                            Uri uri = data.getData();
                            // use the uri to export the csv file
                            handleProductExport(inventory, uri);
                        }
                    }
                }
        );

        // import button
        Button btnImport = findViewById(R.id.btnImport);
        // lambda for importing
        btnImport.setOnClickListener(v -> {
            // create intent to open file picker
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);

            // check for multiple file types
            intent.setType("text/*");
            String[] mimeTypes = {"text/csv", "text/comma-separated-values", "text/plain"};
            intent.putExtra(Intent.EXTRA_MIME_TYPES, mimeTypes);

            // open file picker
            importCsvLauncher.launch(intent);

            // display success message
            Toast.makeText(this, "Inventory imported successfully", Toast.LENGTH_SHORT).show();
        });

        // import default button
        Button btnImportDefault = findViewById(R.id.btnImportDefault);
        // lambda for importing default inventory
        btnImportDefault.setOnClickListener(v -> {
            // clear existing inventory to avoid duplicates
            inventory.getProductList().clear();

            // get an InputStream for the default products.csv file
            InputStream inputStream = getResources().openRawResource(R.raw.products);

            // use the inputStream to import the csv file
            handleProductImport(inputStream);

            // notify recyclerview adapter
            adapter.notifyDataSetChanged();

            // display success message
            Toast.makeText(this, "Default inventory imported successfully", Toast.LENGTH_SHORT).show();
        });

        // export button
        Button btnExport = findViewById(R.id.btnExport);
        // lambda for exporting
        btnExport.setOnClickListener(v -> {
            // create intent to open "Save As" dialog
            Intent intent = new Intent(Intent.ACTION_CREATE_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);

            // set the type of  exported file to .csv
            intent.setType("text/csv");
            // set the title to "export.csv"
            intent.putExtra(Intent.EXTRA_TITLE, "export.csv");

            // open "Save As" dialog
            exportCsvLauncher.launch(intent);

            // display success message
            Toast.makeText(this, "Inventory exported successfully", Toast.LENGTH_SHORT).show();
        });

        // floating action button for help dialog
        FloatingActionButton fabHelp = findViewById(R.id.fabHelp);
        fabHelp.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Info")
                    .setMessage("- Import: Select a .csv file to add a product list to the inventory.\n\n" +
                            "- Export: Type in a file name to export the inventory to a .csv file.")
                    .setPositiveButton("OK", null) // null listener dismisses the dialog
                    .show();
        });
    }

    // method that imports a csv file and adds the products to the inventory
    private void handleProductImport(Uri uri) {
        try {
            // open the file
            InputStream inputStream = getContentResolver().openInputStream(uri);
            // use the inputStream to import the csv file
            handleProductImport(inputStream);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // overload of handleProductImport that imports from an InputStream
    private void handleProductImport(InputStream inputStream) {
        try {
            try (BufferedReader file = new BufferedReader(new InputStreamReader(inputStream))) {
                // skip header line
                file.readLine();
                while (file.ready()) {
                    String line = file.readLine();

                    // split the line into fields
                    String[] fields = line.split(","); // use , as a delimiter
                    for (String field : fields) {
                        System.out.println(field);
                    }

                    // if statement to skip lines with invalid format
                    if (fields.length != 6) {
                        System.out.println("Invalid line format, skipping: " + line);

                        continue; // skip this line if it doesn't have exactly 6 fields
                    }

                    // instantiate the fields into variables
                    String name = fields[0];
                    double price;
                    int quantity;
                    try { // if either the price or quantity fields are invalid, skip this line
                        price = Double.parseDouble(fields[1]);
                        quantity = Integer.parseInt(fields[2]);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid values in price or quantity fields, skipping: " + line);
                        continue; // skip the invalid line
                    }
                    String type = fields[3];
                    int warranty; //electronicProduct attribute, fields[4], "N/A" if not an electronic product
                    GregorianCalendar expiryDate; // foodProduct attribute, fields[5], "N/A" if not a food product

                    // check the type, create the product using the variables, add the product to the inventory
                    switch (type.toLowerCase().trim()) {
                        case "generic": {
                            Product genericProduct = new Product(name, price, quantity);

                            inventory.addProduct(genericProduct);
                            break;
                        }
                        case "electronic": {
                            try { // check if the warranty is valid, and instantiate with value from fields
                                warranty = Integer.parseInt(fields[4]);
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid warranty value, skipping: " + line);
                                continue; // skip the invalid line
                            }
                            ElectronicProduct electronicProduct = new ElectronicProduct(name, price, quantity, warranty);

                            inventory.addProduct(electronicProduct);
                            break;
                        }
                        case "food": {
                            // split fields[5] into another array, using "/" as delimiter
                            String[] dateArray = fields[5].split("-");
                            if (dateArray.length != 3) {
                                System.out.println("Invalid date format, skipping: " + line);
                                continue; // skip the invalid line
                            }
                            String yearString = dateArray[0];
                            String monthString = dateArray[1];
                            String dayString = dateArray[2];
                            int year;
                            int month;
                            int day;
                            // create the individual date variables, check if they are valid
                            try {
                                year = Integer.parseInt(yearString);
                                month = Integer.parseInt(monthString);
                                day = Integer.parseInt(dayString);
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid date component, skipping: " + line);
                                continue; // skip the invalid line
                            }
                            // create the calendar from the variables, check it is valid
                            try {
                                expiryDate = new GregorianCalendar(year, month - 1, day);
                                // validating the date
                                expiryDate.setLenient(false);
                                expiryDate.getTime();
                            } catch (IllegalArgumentException e) {
                                System.out.println("Invalid date value, skipping: " + line);
                                continue; // skip the invalid line
                            }
                            // create the product
                            FoodProduct foodProduct = new FoodProduct(name, price, quantity, expiryDate);
                            inventory.addProduct(foodProduct);
                            break;
                        }
                        default: {
                            System.out.println("Invalid product type, skipping: " + line);
                            break;
                        }
                    }
                }
            } catch (FileNotFoundException ex) {
                ex.printStackTrace();
            }

            // close the stream
            inputStream.close();

            // notify recyclerview adapter
            adapter.notifyDataSetChanged();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // method that will export the inventory to a csv file
    private void handleProductExport(Inventory inventory, Uri uri) {
        try {
            // create bufferedwriter using uri
            OutputStream outputStream = getContentResolver().openOutputStream(uri);
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(outputStream));

            // write headers to the file
            StringBuilder sb = new StringBuilder();
            sb.append("name,");
            sb.append("price,");
            sb.append("quantity,");
            sb.append("type,");
            sb.append("warrantyPeriod,");
            sb.append("expiryDate\n");

            bw.write(sb.toString());

            // put product list into a variable
            ArrayList<Product> tempProductList = inventory.getProductList();
            System.out.println(tempProductList.size());

            // iterate through arraylist and write to file
            for (Product product:tempProductList) {
                // add product entries
                StringBuffer line = new StringBuffer();

                // variable for product types
                String className = product.getClass().getSimpleName();

                line.append(product.getName() + ",");
                line.append(product.getPrice() + ",");
                line.append(product.getQuantityInStock() + ",");

                // logic for determining and appending the type and subclass specific attributes
                switch (className) {
                    case "ElectronicProduct":
                        line.append("electronic,");
                        line.append(((ElectronicProduct)product).getWarrantyPeriod() + ",");
                        line.append("N/A\n");
                        break;
                    case "FoodProduct":
                        line.append("food,");
                        line.append("N/A,");

                        // appending the expiryDate
                        line.append(((FoodProduct)product).getFormattedExpiryDate() + "\n");
                        break;
                    default:
                        line.append("generic,N/A,N/A\n");
                        break;
                }

                bw.write(line.toString());
            }
        } catch (IOException ex) {
            Logger.getLogger(Product.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
