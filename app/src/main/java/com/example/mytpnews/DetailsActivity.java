package com.example.mytpnews;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

public class DetailsActivity extends AppCompatActivity {

    ImageView image;
    TextView title, body;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        image = findViewById(R.id.detailImage);
        title = findViewById(R.id.detailTitle);
        body = findViewById(R.id.detailBody);

        // Receive data from intent
        Intent intent = getIntent();

        String articleTitle = intent.getStringExtra("title");
        String articleBody = intent.getStringExtra("body");
        String articleImage = intent.getStringExtra("image");

        title.setText(articleTitle);
        body.setText(articleBody);

        Glide.with(this)
                .load(articleImage)
                .into(image);
    }
}
