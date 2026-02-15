package com.example.bottomnav.fragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.bottomnav.R;
import com.example.bottomnav.activities.MainActivity;
import com.example.bottomnav.activities.MainActivity2;
import com.example.bottomnav.activities.ProdectDetails;

public class BrandsFragment extends Fragment {

    public BrandsFragment() {
        // Required empty public constructor
    }

    public static BrandsFragment newInstance() {
        return new BrandsFragment();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_brands, container, false);

        ImageView imageView = view.findViewById(R.id.lakme);
        TextView textView = view.findViewById(R.id.text_lakme);
        ImageView image = view.findViewById(R.id.Olay);

//


        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i =new Intent(requireActivity(), MainActivity2.class);
                startActivity(i);

            }
        });
        image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i =new Intent(requireActivity(), ProdectDetails.class);
                startActivity(i);

            }
        });

        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent e = new Intent(requireActivity(),MainActivity2.class);
                startActivity(e);
            }
        });

        return view;
    }
}
