package com.example.mycatalogapp;



import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import com.example.mycatalogapp.adapters.MediaAdapter;
import com.example.mycatalogapp.models.MediaItem;
import com.example.mycatalogapp.models.ReadBooks;
import com.google.firebase.firestore.*;

import java.util.ArrayList;
import java.util.List;

import com.google.firebase.auth.FirebaseAuth;

import android.util.Log;



public class CatalogActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    List<MediaItem> mediaList = new ArrayList<>();

    List<ReadBooks> booksReadList = new ArrayList<>();
    MediaAdapter adapter;
    FirebaseFirestore db;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_catalog);

        Button logOutButton = findViewById(R.id.logoutButton);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MediaAdapter(mediaList,booksReadList ,this::openDetail);
        recyclerView.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();


        loadData();

        logOutButton.setOnClickListener(v->{
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(this, LoginActivity.class));
            Toast.makeText(this, "Vous êtes maintenant déconnecté", Toast.LENGTH_SHORT).show();
        });
    }

    void loadData() {
        db.collection("media").get().addOnSuccessListener(snapshot -> {
            for (DocumentSnapshot doc : snapshot.getDocuments()) {
                MediaItem item = doc.toObject(MediaItem.class);
                item.setId(doc.getId());
                mediaList.add(item);
                Log.d("document : ", "data : " + doc.getData());
            }
            adapter.notifyDataSetChanged();
        });

        String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        Log.d("userId : ", "data : " + userId);
        db.collection("user_media")
                .whereEqualTo("userId", userId)
                .get()
                .addOnSuccessListener(snapshot->{
                   for( DocumentSnapshot doc : snapshot.getDocuments()){
                       ReadBooks bookRead = doc.toObject(ReadBooks.class);
                       booksReadList.add(bookRead);
                       Log.d("user_media : ", "data : " + doc.getData() );
                   }
                })
                .addOnFailureListener(e -> Toast.makeText(this, "Erreur: " + e.getMessage(), Toast.LENGTH_SHORT).show());

    }

    void openDetail(MediaItem item) {
        ReadBooks bookRead = null;
        for(ReadBooks bookread : booksReadList){
            if(bookread != null && bookread.getBookId() != null) {
                if(bookread.getBookId().equals(item.getId())){
                    bookRead = bookread;
                    Log.d("Detail : ", "on rentre ici");
                }
            }
        }
        Log.d("dans le Catalog :", "bookId : " + item.getId());
        Intent i = new Intent(this, DetailActivity.class);
        i.putExtra("title", item.getTitle());
        i.putExtra("description", item.getDescription());
        i.putExtra("imageUrl", item.getImageUrl());
        i.putExtra("bookRead",bookRead);
        i.putExtra("bookId", item.getId());
        startActivity(i);
    }
}

