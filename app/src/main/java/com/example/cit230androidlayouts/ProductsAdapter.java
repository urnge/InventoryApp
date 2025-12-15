package com.example.cit230androidlayouts;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.cit230androidlayouts.inventorymanagement.ElectronicProduct;
import com.example.cit230androidlayouts.inventorymanagement.FoodProduct;
import com.example.cit230androidlayouts.inventorymanagement.Product;

import java.util.List;

/*
    Name: Jeremiah Dela Rosa
    Due Date:
    Assignment: Android Layouts
    Description: Adapter class for recycler view.
 */
public class ProductsAdapter extends RecyclerView.Adapter<ProductsAdapter.ViewHolder> {
    // provide a direct reference to each of the views within a data item
    // used to cache the views within the item layout for fast access
    public class ViewHolder extends RecyclerView.ViewHolder {
        // your holder should contain a member variable
        // for any view that will be set as you render a row
        public TextView tvProductName;
        public TextView tvProductPrice;
        public TextView tvProductQuantity;
        public TextView tvProductWarranty;
        public TextView tvProductExpiry;

        // we also create a constructor that accepts the entire item row
        // and does the view lookups to find each subview
        public ViewHolder(View itemView) {
            // Stores the itemView in a public final member variable that can be used
            // to access the context from any ViewHolder instance
            super(itemView);

            tvProductName = itemView.findViewById(R.id.tvProductName);
            tvProductPrice = itemView.findViewById(R.id.tvProductPrice);
            tvProductQuantity = itemView.findViewById(R.id.tvProductQuantity);
            tvProductWarranty = itemView.findViewById(R.id.tvProductWarranty);
            tvProductExpiry = itemView.findViewById(R.id.tvProductExpiry);
        }
    }

    // Store a member variable for the products
    private List<Product> mProducts;

    // pass in the product array into the constructor
    public ProductsAdapter(List<Product> products) {
        mProducts = products;
    }

    // usually involves inflating a layout from XML and returning the holder
    @Override
    public ProductsAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Context context = parent.getContext();
        LayoutInflater inflater = LayoutInflater.from(context);

        // inflate the custom layout
        View productView = inflater.inflate(R.layout.item_product, parent, false);

        // return a new holder instance
        ViewHolder viewHolder = new ViewHolder(productView);
        return viewHolder;
    }

    // involves populating data into the item through holder
    @Override
    public void onBindViewHolder(ProductsAdapter.ViewHolder holder, int position) {
        // get the data model based on position
        Product product = mProducts.get(position);

        // set item views based on your views and data model
        holder.tvProductName.setText(product.getName());

        holder.tvProductPrice.setText("$" + product.getPrice());

        holder.tvProductQuantity.setText("Qty: " + product.getQuantityInStock());

        // if the product is a member of the ElectronicProduct subclass, display warranty period
        if (product instanceof ElectronicProduct) {
            // cast the product into an ElectronicProduct so that the getter can be used
            ElectronicProduct electronicProduct = (ElectronicProduct) product;
            holder.tvProductWarranty.setText("Warranty: " + electronicProduct.getWarrantyPeriod() + " months");
        } else { // else, display "N/A"
            holder.tvProductWarranty.setText("Warranty: N/A");
        }

        // if the product is a member of the FoodProduct subclass, display expiry date
        if (product instanceof FoodProduct) {
            // cast the product into a FoodProduct so that the getter can be used
            FoodProduct foodProduct = (FoodProduct) product;
            holder.tvProductExpiry.setText("Expiry: " + foodProduct.getFormattedExpiryDate());
        } else { // else, display "N/A"
            holder.tvProductExpiry.setText("Expiry: N/A");
        }
    }

    // method that returns the total amount of items in the list
    @Override
    public int getItemCount() {
        return mProducts.size();
    }
}
