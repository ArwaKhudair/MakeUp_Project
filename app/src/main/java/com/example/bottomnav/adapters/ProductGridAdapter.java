package com.example.bottomnav.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.bottomnav.activities.MyCart;
import com.example.bottomnav.R;
import com.example.bottomnav.activities.ProdectDetails;
import com.example.bottomnav.db.ProductDB;
import com.example.bottomnav.models.Product;

import java.util.List;

public class ProductGridAdapter extends BaseAdapter {

    private Context context;
    private List<Product> productList;
    private ProductDB productDB;

    public ProductGridAdapter(Context context, List<Product> productList) {
        this.context = context;
        this.productList = productList;
        this.productDB = new ProductDB(context);
    }

    @Override
    public int getCount() {
        return productList.size();
    }

    @Override
    public Object getItem(int position) {
        return productList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return productList.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
        }

        Product product = productList.get(position);

        ImageView image = convertView.findViewById(R.id.product_image);
        TextView name = convertView.findViewById(R.id.product_name);
        TextView price = convertView.findViewById(R.id.product_price);
        TextView hourPrice = convertView.findViewById(R.id.product_hour_price);
        Button buyBtn = convertView.findViewById(R.id.buy_button);
        ImageView btnFavorite = convertView.findViewById(R.id.btn_add_favorite);

        image.setImageResource(product.getImage());
        name.setText(product.getName());
        price.setText( product.getPrice());
        hourPrice.setText( product.getHour_price());

        // Check if already favorite and update icon
        if (productDB.isProductExists(product.getName())) {
            btnFavorite.setImageResource(android.R.drawable.btn_star_big_on);
        } else {
            btnFavorite.setImageResource(android.R.drawable.btn_star_big_off);
        }

        // Add to favorites on click
        btnFavorite.setOnClickListener(v -> {
            if (productDB.isProductExists(product.getName())) {
                Toast.makeText(context, "Already in favorites!", Toast.LENGTH_SHORT).show();
            } else {
                if (productDB.insertProduct(product.getName(), product.getPrice())) {
                    btnFavorite.setImageResource(android.R.drawable.btn_star_big_on);
                    Toast.makeText(context, "Added to favorites!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(context, "Failed to add", Toast.LENGTH_SHORT).show();
                }
            }
        });

        buyBtn.setOnClickListener(v -> {
            Intent intent = new Intent(context, MyCart.class);
            context.startActivity(intent);
        });

        image.setOnClickListener(v -> {
            Intent intent = new Intent(context, ProdectDetails.class);
            context.startActivity(intent);
        });
        name.setOnClickListener(v -> {
            Intent intent = new Intent(context, ProdectDetails.class);
            context.startActivity(intent);
        });

        return convertView;
    }
}
