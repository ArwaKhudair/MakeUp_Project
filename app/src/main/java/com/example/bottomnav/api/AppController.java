package com.example.bottomnav.api;

import android.app.Application;
import android.text.TextUtils;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.ImageLoader;
import com.android.volley.toolbox.Volley;

public class AppController extends Application  {
    public static final String TAG =AppController.class.getSimpleName();

    public static final String link_entries ="https://jsonplaceholder.typicode.com/posts";
    public static final String link = "https://bloodbank.doos.info/api/";
    public static final String link_register = link + "register";
    public static final String link_login = link + "login";
    public static final String countries = "https://api.publicapis.org/entries";
    public static final String link_donateorseek=link+"bb_request";
    public static final String link_add_medicalhistory=link+"medical_history";
    public static final String link_profile=link+"profile";

    private RequestQueue mRequestQueue;
    private ImageLoader mImageLoader;
    private static AppController mInstance;

    @Override
    public void onCreate() {
        super.onCreate();
        mInstance = this;
        Toast.makeText(this, "AppController started", Toast.LENGTH_SHORT).show();
    }

    public static synchronized AppController getInstance() {
        return mInstance;
    }
    public RequestQueue getRequestQueue() {
        if (mRequestQueue == null) {
            mRequestQueue = Volley.newRequestQueue(getApplicationContext());
        }
        return mRequestQueue;
    }
    public <T> void addToRequestQueue(Request<T> req, String tag) {
        // set the default tag if tag is empty
        req.setTag(TextUtils.isEmpty(tag) ? TAG : tag);
        getRequestQueue().add(req);
    }
    public <T> void addToRequestQueue(Request<T> req) {
        req.setTag(TAG);
        getRequestQueue().add(req);
    }
    public void cancelPendingRequests(Object tag) {
        if (mRequestQueue != null) {
            mRequestQueue.cancelAll(tag);
        }
    }









}