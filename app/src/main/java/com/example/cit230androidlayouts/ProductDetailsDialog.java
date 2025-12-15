package com.example.cit230androidlayouts;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

import com.example.cit230androidlayouts.inventorymanagement.ElectronicProduct;
import com.example.cit230androidlayouts.inventorymanagement.FoodProduct;
import com.example.cit230androidlayouts.inventorymanagement.Inventory;
import com.example.cit230androidlayouts.inventorymanagement.Product;

import java.util.Calendar;
import java.util.GregorianCalendar;

/*
    Name: Jeremiah Dela Rosa
    Due Date:
    Assignment: Android Layouts
    Description: Dialog screen that will allow the user to edit the attributes of a product, or create a new product.
 */

public class ProductDetailsDialog extends DialogFragment {

    private static final String ARG_PRODUCT_NAME = "productName";
    private boolean isEditMode = false; // Flag to determine if in edit mode

    // create an inventory field
    private Inventory inventory;

    // use a newInstance() method to pass in the search product's name from the activity
    // used to search for a product in the inventory
    public static ProductDetailsDialog newInstance(String productName) {
        ProductDetailsDialog fragment = new ProductDetailsDialog();
        Bundle args = new Bundle();
        args.putString(ARG_PRODUCT_NAME, productName); // put the product name in the bundle
        fragment.setArguments(args);
        return fragment;
    }

    // an overload of newInstance() that does not take any arguments
    // used when adding a new product to the inventory
    public static ProductDetailsDialog newInstance() {
        return new ProductDetailsDialog();
    }


    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        // create AlertDialog builder
        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());

        // set the view for the dialog
        LayoutInflater inflater = requireActivity().getLayoutInflater();
        View view = inflater.inflate(R.layout.dialog_product_details, null);
        builder.setView(view);

        // initialize the inventory
        InventoryApp app = (InventoryApp) getActivity().getApplication();
        inventory = app.getInventory();

        // determine which constructor to use (search product or add product)
        String productName;
        Product product = null; // can be null when adding a new product
        if (getArguments() != null) {
            productName = getArguments().getString(ARG_PRODUCT_NAME);
            if (productName != null) {
                   isEditMode = true;
                   product = inventory.getProductByName(productName);
            }
        } else {
            productName = null;
        }

        // set the title of the dialog, based isEditMode
        if (isEditMode) {
            builder.setTitle("Edit Product");
        } else {
            builder.setTitle("Add Product");
        }

        // initialize views
        // EditTexts for generic products
        EditText etSearchProductName = view.findViewById(R.id.etSearchProductName);
        EditText etSearchProductPrice = view.findViewById(R.id.etSearchProductPrice);
        EditText etSearchProductQuantity = view.findViewById(R.id.etSearchProductQuantity);
        // RadioButtons
        RadioGroup rgSearchProductType = view.findViewById(R.id.rgSearchProductType);
        RadioButton rbSearchProductTypeGeneric = view.findViewById(R.id.rbSearchProductTypeGeneric);
        RadioButton rbSearchProductTypeElectronic = view.findViewById(R.id.rbSearchProductTypeElectronic);
        RadioButton rbSearchProductTypeFood = view.findViewById(R.id.rbSearchProductTypeFood);
        // Warranty and ExpiryDate EditTexts
        EditText etSearchProductWarranty = view.findViewById(R.id.etSearchProductWarranty);
        EditText etSearchProductExpiryMonth = view.findViewById(R.id.etSearchProductExpiryMonth);
        EditText etSearchProductExpiryDay = view.findViewById(R.id.etSearchProductExpiryDay);
        EditText etSearchProductExpiryYear = view.findViewById(R.id.etSearchProductExpiryYear);
        // get warranty and expiry TextViews so their visibility can be toggled
        TextView tvSearchProductWarranty = view.findViewById(R.id.tvSearchProductWarranty);
        TextView tvSearchProductExpiry = view.findViewById(R.id.tvSearchProductExpiry);

        // if in edit mode, populate the fields
        if (isEditMode && product != null) {
            // set text for generic product values
            etSearchProductName.setText(product.getName());
            etSearchProductPrice.setText(String.valueOf(product.getPrice()));
            etSearchProductQuantity.setText(String.valueOf(product.getQuantityInStock()));

            // hide all subclass fields
            tvSearchProductWarranty.setVisibility(View.GONE);
            etSearchProductWarranty.setVisibility(View.GONE);
            tvSearchProductExpiry.setVisibility(View.GONE);
            etSearchProductExpiryMonth.setVisibility(View.GONE);
            etSearchProductExpiryDay.setVisibility(View.GONE);
            etSearchProductExpiryYear.setVisibility(View.GONE);

            // determine the product type to initialize RadioButtons and EditTexts
            // corresponding to subclass specific attributes
            String className = product.getClass().getSimpleName();
            // logic to determine which radio button to initialize,
            // and which EditTexts to initialize/hide
            switch (className) {
                case "ElectronicProduct":
                    // check the correct RadioButton
                    rbSearchProductTypeElectronic.setChecked(true);

                    // show the corresponding field
                    tvSearchProductWarranty.setVisibility(View.VISIBLE);
                    etSearchProductWarranty.setVisibility(View.VISIBLE);

                    // cast product to subclass to set values for the field
                    ElectronicProduct electronicProduct = (ElectronicProduct) product;
                    etSearchProductWarranty.setText(String.valueOf(electronicProduct.getWarrantyPeriod()));

                    break;
                case "FoodProduct":
                    // check the correct RadioButton
                    rbSearchProductTypeFood.setChecked(true);

                    // show the corresponding fields
                    tvSearchProductExpiry.setVisibility(View.VISIBLE);
                    etSearchProductExpiryMonth.setVisibility(View.VISIBLE);
                    etSearchProductExpiryDay.setVisibility(View.VISIBLE);
                    etSearchProductExpiryYear.setVisibility(View.VISIBLE);

                    // cast product to subclass to set values for the fields
                    FoodProduct foodProduct = (FoodProduct) product;

                    // set the values for the fields
                    etSearchProductExpiryMonth.setText(String.valueOf(foodProduct.getExpiryDate().get(Calendar.MONTH) + 1));
                    etSearchProductExpiryDay.setText(String.valueOf(foodProduct.getExpiryDate().get(Calendar.DAY_OF_MONTH)));
                    etSearchProductExpiryYear.setText(String.valueOf(foodProduct.getExpiryDate().get(Calendar.YEAR)));

                    break;
                default:
                    // check the correct RadioButton
                    rbSearchProductTypeGeneric.setChecked(true);
                    break;
            }
        }

        // In "Add Mode" all fields will be blank

        // listener for the RadioGroup that dynamically shows/hides fields
        // Add a listener to the RadioGroup to dynamically show/hide fields
        rgSearchProductType.setOnCheckedChangeListener((group, checkedId) -> {
            // hide all specific fields and clear them
            tvSearchProductWarranty.setVisibility(View.GONE);
            etSearchProductWarranty.setVisibility(View.GONE);
            etSearchProductWarranty.setText(""); // Clear text
            tvSearchProductExpiry.setVisibility(View.GONE);
            etSearchProductExpiryMonth.setVisibility(View.GONE);
            etSearchProductExpiryDay.setVisibility(View.GONE);
            etSearchProductExpiryYear.setVisibility(View.GONE);
            etSearchProductExpiryMonth.setText(""); // Clear text
            etSearchProductExpiryDay.setText("");   // Clear text
            etSearchProductExpiryYear.setText("");  // Clear text

            // show the fields for the newly selected type
            if (checkedId == R.id.rbSearchProductTypeElectronic) {
                tvSearchProductWarranty.setVisibility(View.VISIBLE);
                etSearchProductWarranty.setVisibility(View.VISIBLE);
            } else if (checkedId == R.id.rbSearchProductTypeFood) {
                tvSearchProductExpiry.setVisibility(View.VISIBLE);
                etSearchProductExpiryMonth.setVisibility(View.VISIBLE);
                etSearchProductExpiryDay.setVisibility(View.VISIBLE);
                etSearchProductExpiryYear.setVisibility(View.VISIBLE);
            }
        });

        // add dialog action buttons

        // "Submit Changes" button (positive action)
        builder.setPositiveButton("Submit Changes", (dialog, which) -> {
            // check which RadioButton is selected for product type
            int selectedRadioButtonId = rgSearchProductType.getCheckedRadioButtonId();

            // create a new product
            Product newProduct;

            // get the generic values from the EditTexts
            String newName = etSearchProductName.getText().toString();
            double newPrice;
            int newQuantity;

            try {
                newPrice = Double.parseDouble(etSearchProductPrice.getText().toString());
                newQuantity = Integer.parseInt(etSearchProductQuantity.getText().toString());

                // logic to instantiate the new product object with values based on selected type
                if (selectedRadioButtonId == R.id.rbSearchProductTypeElectronic) {
                    // get the new warranty from the EditText
                    int newWarranty = Integer.parseInt(etSearchProductWarranty.getText().toString());

                    // make newProduct an ElectronicProduct
                    newProduct = new ElectronicProduct(newName, newPrice, newQuantity, newWarranty);
                } else if (selectedRadioButtonId == R.id.rbSearchProductTypeFood) {
                    // get month, day, year values from EditTexts
                    int newMonth = Integer.parseInt(etSearchProductExpiryMonth.getText().toString());
                    int newDay = Integer.parseInt(etSearchProductExpiryDay.getText().toString());
                    int newYear = Integer.parseInt(etSearchProductExpiryYear.getText().toString());

                    if (!isValidDate(newYear, newMonth, newDay)) {
                        new AlertDialog.Builder(getContext())
                                .setTitle("Invalid Date")
                                .setMessage("Please enter a valid date.")
                                .setPositiveButton("OK", null)
                                .show();
                        // Return to prevent product creation with invalid date
                        return;
                    }

                    // make a new expiryDate from these values
                    GregorianCalendar newExpiryDate = new GregorianCalendar(newYear, newMonth - 1, newDay);
                    // prevent lenient date interpretation (e.g., Feb 30 becoming Mar 1 or 2)
                    newExpiryDate.setLenient(false);

                    // make newProduct a FoodProduct
                    newProduct = new FoodProduct(newName, newPrice, newQuantity, newExpiryDate);
                } else {
                    // make newProduct a GenericProduct
                    newProduct = new Product(newName, newPrice, newQuantity);
                }

                if (isEditMode) {
                    // find the index of the original product
                    int productIndex = inventory.findProductIndexByName(productName);

                    // replace the original product with the new product
                    inventory.replaceProduct(productIndex, newProduct);
                } else {
                    // in add mode, just add the product to the inventory
                    inventory.addProduct(newProduct);
                }

            } catch (NumberFormatException nfe) {
                // display error for invalid number input
                new AlertDialog.Builder(getContext())
                        .setTitle("Invalid Input")
                        .setMessage("Please enter valid numbers for price, quantity, and other numeric fields.")
                        .setPositiveButton("OK", null)
                        .show();
            } catch (IllegalArgumentException e) {
                // This will now only catch other illegal arguments, like from the date validation
                new AlertDialog.Builder(getContext())
                        .setTitle("Invalid Date")
                        .setMessage("The date you entered (e.g., Feb 30) is not a real date. Please correct it.")
                        .setPositiveButton("OK", null)
                        .show();
            }
        });

        // "Delete Product" button (negative action), should only be visible in edit mode
        if (isEditMode) {
            builder.setNegativeButton("Delete Product", (dialog, which) -> {
                // remove the product from the inventory
                inventory.removeProduct(productName);
            });

        }

        // "Cancel" button (neutral action)
        builder.setNeutralButton("Cancel", (dialog, which) -> {
            // dismiss the dialog
            dialog.dismiss();
        });

        return builder.create();
    }

    private boolean isValidDate(int year, int month, int day) {
        if (year < 1 || month < 1 || month > 12 || day < 1 || day > 31) {
            return false;
        }
        try {
            // Use GregorianCalendar's own validation by setting lenient to false
            GregorianCalendar cal = new GregorianCalendar();
            cal.setLenient(false);
            cal.set(year, month - 1, day);
            // This will throw an exception if the date is invalid (e.g., April 31)
            cal.getTime();
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
