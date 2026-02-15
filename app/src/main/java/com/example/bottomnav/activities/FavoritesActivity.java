package com.example.bottomnav.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bottomnav.R;
import com.example.bottomnav.adapters.FavoriteAdapter;
import com.example.bottomnav.db.ProductDB;
import com.example.bottomnav.models.Product;

import java.util.ArrayList;

public class FavoritesActivity extends AppCompatActivity implements FavoriteAdapter.OnFavoriteDeleteListener {

    RecyclerView recyclerView;
    TextView tvEmpty;
    ProductDB productDB;
    FavoriteAdapter adapter;
    ArrayList<Product> productList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        recyclerView = findViewById(R.id.recycler_favorites);
        tvEmpty = findViewById(R.id.tv_empty);
        
        productDB = new ProductDB(this);
        
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        loadProducts();
    }

    private void loadProducts() {
        productList = productDB.getAllProduct();
        
        if (productList.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            adapter = new FavoriteAdapter(this, productList, this);
            recyclerView.setAdapter(adapter);
        }
    }

    @Override
    public void onDelete(int id, int position) {
        if (productDB.deleteProduct(id)) {
            productList.remove(position);
            adapter.notifyItemRemoved(position);
            Toast.makeText(this, "Product removed", Toast.LENGTH_SHORT).show();
            
            if (productList.isEmpty()) {
                tvEmpty.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProducts();
    }
}
