package com.example.bottomnav.fragment.dashboard;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.bottomnav.R;
import com.example.bottomnav.adapters.ProductAdapter;
import com.example.bottomnav.db.ProductDB;
import com.example.bottomnav.models.Product;

import java.util.ArrayList;

public class DashboardFragment extends Fragment {

    private DashboardViewModel dashboardViewModel;
    ArrayList<Product> arrayList = new ArrayList<>();
    ProductAdapter productAdapter;
    ProductDB db ;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
        ViewGroup container,
        Bundle savedInstanceState) {

        dashboardViewModel = new ViewModelProvider(this).get(DashboardViewModel.class);
        View root = inflater.inflate(R.layout.fragment_dashboard, container, false);
        db = new ProductDB(getContext());
        arrayList = db.getAllProduct();
        ListView listView = root.findViewById(R.id.listView);
        ArrayList<String> students_name = new ArrayList<>();
        productAdapter = new ProductAdapter(getContext(), arrayList);
        listView.setAdapter(productAdapter);

        return root;
    }
}
