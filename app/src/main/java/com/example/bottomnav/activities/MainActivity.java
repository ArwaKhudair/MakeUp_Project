package com.example.bottomnav.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.bottomnav.R;
import com.example.bottomnav.adapters.ProductGridAdapter;
import com.example.bottomnav.databinding.ActivityMainBinding;
import com.example.bottomnav.fragments.BrandsFragment;
import com.example.bottomnav.fragments.HeaderFragment;
import com.example.bottomnav.fragments.ProductsFragment;
import com.example.bottomnav.models.Product;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private GridView gridView;
    private List<Product> productList;
    private ProductGridAdapter adapter;
    BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());





        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(
                    systemBars.left,
                    systemBars.top,
                    systemBars.right,
                    systemBars.bottom
            );
            return insets;
        });

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.header_container, new HeaderFragment())
                .replace(R.id.brands_container, new BrandsFragment())
                .replace(R.id.products_container, new ProductsFragment())
                .commit();

        // Bottom Navigation - 3 أزرار
        bottomNav = findViewById(R.id.bottom_nav);
        bottomNav.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                
                if (id == R.id.navigation_home) {

                    startActivity(new Intent(MainActivity.this, FavoritesActivity.class));
                    return true;
                } else if (id == R.id.navigation_myspace) {
                    // My Space
                    startActivity(new Intent(MainActivity.this, MyCart.class));
                    return true;
                } else if (id == R.id.navigation_profile) {
                    // Profile
                    startActivity(new Intent(MainActivity.this, Register.class));
                    return true;
                }
                return false;
            }
        });
    }
}
