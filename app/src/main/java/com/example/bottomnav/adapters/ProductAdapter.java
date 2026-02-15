package com.example.bottomnav.adapters;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import com.example.bottomnav.R;
import com.example.bottomnav.models.Product;

import java.util.ArrayList;

public class ProductAdapter extends BaseAdapter {
    Context context;
    ArrayList<Product> productArrayList = new ArrayList<>();
    LayoutInflater inflater;

    public ProductAdapter(Context context, ArrayList<Product> productArrayList) {
        this.context = context;
        this.productArrayList = productArrayList;
        inflater= (LayoutInflater)context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }

    @Override
    public int getCount() {
        return productArrayList.size();
    }

    @Override
    public Object getItem(int position) {
        return productArrayList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return productArrayList.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View root = inflater.inflate(R.layout.product_design, null);  // ✅ Changed to item_product

        ImageView olay1 = root.findViewById(R.id.olay1);
        TextView Ureal = root.findViewById(R.id.Ureal);
        TextView series = root.findViewById(R.id.series);
        TextView series1 = root.findViewById(R.id.series1);
        RatingBar rating = root.findViewById(R.id.rb_star);

        Product product = productArrayList.get(position);

        olay1.setImageResource(product.getImage());
        Ureal.setText(product.getName());
        series.setText(product.getPrice());
        series1.setText(product.getHour_price());
        rating.setRating(product.getRating());

        return root;
    }
}
