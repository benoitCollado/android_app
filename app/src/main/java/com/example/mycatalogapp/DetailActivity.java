package com.example.mycatalogapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import com.bumptech.glide.Glide;

public class DetailActivity extends AppCompatActivity {

    ImageView image;
    TextView title, description;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Button backButton = findViewById(R.id.btnBackToCatalog);

        image = findViewById(R.id.detailImage);
        title = findViewById(R.id.detailTitle);
        description = findViewById(R.id.detailDescription);

        title.setText(getIntent().getStringExtra("title"));
        description.setText(getIntent().getStringExtra("description"));
        Glide.with(this).load(getIntent().getStringExtra("imageUrl")).into(image);

        backButton.setOnClickListener(v -> finish());
    }
}

