package com.example.bottomnav.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bottomnav.R;
import com.example.bottomnav.models.Product;

import java.util.ArrayList;

public class FavoriteAdapter extends RecyclerView.Adapter<FavoriteAdapter.FavoriteViewHolder> {

    Context context;
    ArrayList<Product> productList;
    OnFavoriteDeleteListener deleteListener;

    public interface OnFavoriteDeleteListener {
        void onDelete(int id, int position);
    }

    public FavoriteAdapter(Context context, ArrayList<Product> productList, OnFavoriteDeleteListener listener) {
        this.context = context;
        this.productList = productList;
        this.deleteListener = listener;
    }

    @NonNull
    @Override
    public FavoriteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_favorite, parent, false);
        return new FavoriteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FavoriteViewHolder holder, int position) {
        Product product = productList.get(position);
        holder.tvName.setText(product.getName());
        
        String price = product.getPrice();
        if (price != null && !price.isEmpty()) {
            holder.tvPrice.setText(price);
            holder.tvPrice.setVisibility(View.VISIBLE);
        } else {
            holder.tvPrice.setVisibility(View.GONE);
        }

        holder.btnDelete.setOnClickListener(v -> {
            if (deleteListener != null) {
                deleteListener.onDelete(product.getId(), holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    public static class FavoriteViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvPrice;
        ImageButton btnDelete;

        public FavoriteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_favorite_name);
            tvPrice = itemView.findViewById(R.id.tv_favorite_price);
            btnDelete = itemView.findViewById(R.id.btn_delete_favorite);
        }
    }
}
