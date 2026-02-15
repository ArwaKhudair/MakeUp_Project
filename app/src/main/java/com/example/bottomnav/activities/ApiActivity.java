package com.example.bottomnav.activities;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.example.bottomnav.R;
import com.example.bottomnav.api.AppController;
import com.example.bottomnav.models.Entries;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Map;

public class ApiActivity extends AppCompatActivity {

    ArrayList<Entries> arrayList;

    @Override

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_api);

        arrayList = new ArrayList<>();
        getAllEntries();
    }

    private void getAllEntries() {
        String link = AppController.link_entries;

        JsonArrayRequest js = new JsonArrayRequest(
                Request.Method.GET,
                link,
                null,
                response -> {
                    try {
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject jsonObject = response.getJSONObject(i);

                            int userId = jsonObject.getInt("userId");
                            int id = jsonObject.getInt("id");
                            String title = jsonObject.getString("title");
                            String body = jsonObject.getString("body");

                            Entries e = new Entries(userId, id, title, body);
                            arrayList.add(e);
                        }

                        Toast.makeText(ApiActivity.this,
                                "Loaded: " + arrayList.size() + " posts",
                                Toast.LENGTH_SHORT).show();

                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(ApiActivity.this,
                                "JSON Error: " + e.getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                },
                error -> Toast.makeText(ApiActivity.this,
                        "Volley Error: " + error.getMessage(),
                        Toast.LENGTH_LONG).show()
        );

        AppController.getInstance().addToRequestQueue(js);
    }
}