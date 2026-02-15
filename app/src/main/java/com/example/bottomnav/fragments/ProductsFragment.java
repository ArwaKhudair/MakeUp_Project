package com.example.bottomnav.fragments;

import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.bottomnav.R;
import com.example.bottomnav.adapters.ProductGridAdapter;
import com.example.bottomnav.db.ProductDB;
import com.example.bottomnav.models.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductsFragment extends Fragment {

    private GridView gridView;
    private List<Product> productList;
    private ProductDB productDB;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_products, container, false);

        productDB = new ProductDB(getContext());
        
        gridView = view.findViewById(R.id.grid_view);
        TextView addFavorite = view.findViewById(R.id.add_favorite);
        
        productList = new ArrayList<>();
        productList.add(new Product(1, "Ureal Blur perfect", 4, "$15.00", "$20.00", R.drawable.unreal));
        productList.add(new Product(2, "Total Effects in one", 3, "$20.00", "$30.00", R.drawable.total_effect));
        productList.add(new Product(3, "Flawless Skin", 5, "$30.00", "$40.00", R.drawable.lakme2));
        productList.add(new Product(4, "Real Results", 4, "$40.00", "$50.00", R.drawable.olay1));
        productList.add(new Product(5, "Seamless Glow", 4, "$35.00", "$45.00", R.drawable.lakme_1));
        productList.add(new Product(6, "Perfect Coverage", 4, "$40.00", "$50.00", R.drawable.sulwhasoo));

        ProductGridAdapter adapter = new ProductGridAdapter(requireContext(), productList);
        gridView.setAdapter(adapter);

        // Add Favorite Button Click
        addFavorite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAddFavoriteDialog();
            }
        });

        return view;
    }

    private void showAddFavoriteDialog() {
        Dialog dialog = new Dialog(getContext());
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.add_product);

        EditText etName = dialog.findViewById(R.id.et_name);
        EditText etPrice = dialog.findViewById(R.id.et_price);
        Button btnSave = dialog.findViewById(R.id.btn_save);
        Button btnCancel = dialog.findViewById(R.id.btn_cancel);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = etName.getText().toString().trim();
                String price = etPrice.getText().toString().trim();

                if (name.isEmpty()) {
                    Toast.makeText(getContext(), "Please enter product name", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (productDB.isProductExists(name)) {
                    Toast.makeText(getContext(), "Product already exists!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (productDB.insertProduct(name, price)) {
                    Toast.makeText(getContext(), "Product Added!", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                } else {
                    Toast.makeText(getContext(), "Failed to add", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });

        dialog.show();
    }
}
