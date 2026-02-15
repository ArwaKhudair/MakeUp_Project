package com.example.bottomnav.fragment.home;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.bottomnav.R;
import com.example.bottomnav.activities.FavoritesActivity;
import com.example.bottomnav.db.ProductDB;

public class HomeFragment extends Fragment {

    private HomeViewModel homeViewModel;
    ProductDB productDB;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        homeViewModel = new ViewModelProvider(this).get(HomeViewModel.class);
        View root = inflater.inflate(R.layout.fragment_home, container, false);
        
        productDB = new ProductDB(getContext());
        
        Button btnAddFavorite = root.findViewById(R.id.btn_add_favorite);
        Button btnViewFavorites = root.findViewById(R.id.btn_view_favorites);

        // Open Add Favorite Dialog
        btnAddFavorite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showAddFavoriteDialog();
            }
        });

        // Go to Favorites Activity
        btnViewFavorites.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), FavoritesActivity.class);
                startActivity(intent);
            }
        });

        return root;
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
