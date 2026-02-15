package com.example.bottomnav.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bottomnav.R;
import com.example.bottomnav.adapters.CartAdapter;
import com.example.bottomnav.models.Product;

import java.util.ArrayList;

public class MyCart extends AppCompatActivity {

    RecyclerView rv;
    ArrayList<Product> productArrayList;
    CartAdapter cartAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_my_cart);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ImageView imageView = findViewById(R.id.arrow);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        rv = findViewById(R.id.rv);
        productArrayList = new ArrayList<>();

        //int id, String name, int rating, String price, String hour_price, int image
        productArrayList.add(new Product(1, "Retinol 24 Night Smoothing Seru", 3, "Explore women seru", "$820.00", R.drawable.olay1));
        productArrayList.add(new Product(2, "Retinol Advanced Renewal Night Gel", 3, "Explore women Night", "$350.00", R.drawable.lakme_1));
        productArrayList.add(new Product(3, "Ultimate Glam Foundation", 3, "Explore women found", "$560.00", R.drawable.lakme2));

        cartAdapter = new CartAdapter(productArrayList, MyCart.this);
        rv.setLayoutManager(new LinearLayoutManager(MyCart.this, RecyclerView.VERTICAL, false));
        rv.setAdapter(cartAdapter);
    }
}