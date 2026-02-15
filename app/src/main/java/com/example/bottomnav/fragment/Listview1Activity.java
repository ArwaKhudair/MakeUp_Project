package com.example.bottomnav.fragment;

import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bottomnav.R;
import com.example.bottomnav.adapters.ProductAdapter;
import com.example.bottomnav.models.Product;

import java.util.ArrayList;

public class Listview1Activity extends AppCompatActivity {
    ListView lv;
    ProductAdapter adapter;
    ArrayList<Product> productArrayList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.listview1);
       lv = findViewById(R.id.lv_employees);
       productArrayList = new ArrayList<>();

       productArrayList.add(new Product(1,"Retinol 24 Night Smoothing Seru", 3,"$820.00","Explore women seru",R.drawable.olay1));
        productArrayList.add(new Product(2,"Retinol Advanced Renewal Night Gel", 3,"$350.00","Explore women Night",R.drawable.lakme_1));
        productArrayList.add(new Product(3,"Ultimate Glam Foundation", 3,"$560.00","Explore women found",R.drawable.lakme2));
        adapter= new ProductAdapter(Listview1Activity.this, productArrayList);
        lv.setAdapter(adapter);
    }
}