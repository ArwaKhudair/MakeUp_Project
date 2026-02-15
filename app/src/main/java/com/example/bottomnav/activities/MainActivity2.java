package com.example.bottomnav.activities;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.GridView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.bottomnav.R;
import com.example.bottomnav.adapters.ProductGridAdapter;
import com.example.bottomnav.models.Product;

import java.util.ArrayList;
import java.util.List;

public class MainActivity2 extends AppCompatActivity {
    private GridView gridView;
    private List<Product> productList;
    private ProductGridAdapter adapter;

    @SuppressLint("ResourceAsColor")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(
                    systemBars.left,
                    systemBars.top,
                    systemBars.right,
                    systemBars.bottom
            );
            return insets;
        });
        View imageView = findViewById(R.id.arrow);


        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i =new Intent(MainActivity2.this,MainActivity.class);
                startActivity(i);

            }
        });
        gridView = findViewById(R.id.grid_view);  // make sure this matches your layout

        productList = new ArrayList<>();
        productList.add(new Product(1, "Ureal Blur perfect", 4, "$15.00", "$20.00", R.drawable.unreal));
        productList.add(new Product(2, "Total Effects in one", 3, "$20.00", "$30.00", R.drawable.total_effect));
        productList.add(new Product(3, "Flawless Skin", 5, "$30.00", "$40.00", R.drawable.lakme2));
        productList.add(new Product(4, "Real Results", 4, "$40.00", "$50.00", R.drawable.olay1));
        productList.add(new Product(4, "Seamless Glow", 4, "$35.00", "$45.00", R.drawable.lakme_1));
        productList.add(new Product(4, "Perfect Coverage", 4, "$40.00", "$50.00", R.drawable.sulwhasoo));


        adapter = new ProductGridAdapter(this, productList);
        gridView.setAdapter(adapter);

    }

}
