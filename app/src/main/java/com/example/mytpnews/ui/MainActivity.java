package com.example.mytpnews.ui;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.example.mytpnews.R;
import com.example.mytpnews.adapters.ArticleAdapter;
import com.example.mytpnews.helpers.GsonHelper;
import com.example.mytpnews.helpers.VolleyHelper;
import com.example.mytpnews.models.Article;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ArticleAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Connect XML layout
        setContentView(R.layout.activity_main);

        // Find RecyclerView from XML
        recyclerView = findViewById(R.id.recyclerView);

        // Set layout style (vertical list)
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Start loading data
        loadData();
    }

    private void loadData() {

        // API URL
        String url = "https://jsonplaceholder.typicode.com/posts";

        // Create GET request
        StringRequest request = new StringRequest(
                Request.Method.GET,
                url,

                // SUCCESS
                response -> {

                    // Convert JSON into List<Article>
                    List<Article> articles = GsonHelper.parseJson(response);

                    // Create adapter
                    adapter = new ArticleAdapter(articles);

                    // Attach adapter to RecyclerView
                    recyclerView.setAdapter(adapter);
                },

                // ERROR
                error -> {
                    Toast.makeText(this,
                            "Erreur réseau",
                            Toast.LENGTH_SHORT).show();
                }
        );

        // Send request using VolleyHelper
        VolleyHelper.getInstance(this)
                .addToRequestQueue(request);
    }
}
