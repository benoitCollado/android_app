package com.example.mycatalogapp;



import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;

import com.example.mycatalogapp.adapters.MediaAdapter;
import com.example.mycatalogapp.models.MediaItem;
import com.google.firebase.firestore.*;

import java.util.ArrayList;
import java.util.List;


public class CatalogActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    List<MediaItem> mediaList = new ArrayList<>();
    MediaAdapter adapter;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_catalog);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MediaAdapter(mediaList, this::openDetail);
        recyclerView.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();
        loadData();
    }

    void loadData() {
        db.collection("media").get().addOnSuccessListener(snapshot -> {
            for (DocumentSnapshot doc : snapshot.getDocuments()) {
                MediaItem item = doc.toObject(MediaItem.class);
                mediaList.add(item);
            }
            adapter.notifyDataSetChanged();
        });
    }

    void openDetail(MediaItem item) {
        Intent i = new Intent(this, DetailActivity.class);
        i.putExtra("title", item.getTitle());
        i.putExtra("description", item.getDescription());
        i.putExtra("imageUrl", item.getImageUrl());
        startActivity(i);
    }
}

