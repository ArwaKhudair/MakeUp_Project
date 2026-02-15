package com.example.bottomnav.adapters;

import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bottomnav.R;
import com.example.bottomnav.activities.ProdectDetails;
import com.example.bottomnav.models.Product;

import java.util.ArrayList;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolderClass> {

    ArrayList<Product> arrayList;
    Activity activity;

    public CartAdapter(ArrayList<Product> arrayList, Activity activity) {
        this.arrayList = arrayList;
        this.activity = activity;
    }

    @NonNull
    @Override
    public CartAdapter.ViewHolderClass onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.product_design, parent, false);
        return new ViewHolderClass(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartAdapter.ViewHolderClass holder, int position) {
        holder.productImage.setImageResource(arrayList.get(position).getImage());
        holder.productName.setText(arrayList.get(position).getName());
        holder.productDescription.setText(arrayList.get(position).getPrice());
        holder.productPrice.setText(arrayList.get(position).getHour_price());
        holder.ratingBar.setRating(arrayList.get(position).getRating());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(activity, ProdectDetails.class);
                activity.startActivity(i);
            }
        });
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class ViewHolderClass extends RecyclerView.ViewHolder {
        ImageView productImage;
        TextView productName;
        TextView productDescription;
        TextView productPrice;
        RatingBar ratingBar;

        public ViewHolderClass(@NonNull View itemView) {
            super(itemView);
            productImage = itemView.findViewById(R.id.olay1);
            productName = itemView.findViewById(R.id.Ureal);
            productDescription = itemView.findViewById(R.id.series);
            productPrice = itemView.findViewById(R.id.series1);
            ratingBar = itemView.findViewById(R.id.rb_star);
        }
    }
}
