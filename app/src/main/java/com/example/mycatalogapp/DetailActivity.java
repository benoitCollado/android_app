package com.example.mycatalogapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import com.bumptech.glide.Glide;
import com.example.mycatalogapp.models.ReadBooks;
import android.content.Intent;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import android.util.Log;

public class DetailActivity extends AppCompatActivity {

    ImageView image;
    TextView title, description;

    FirebaseFirestore db;
    String userId;
    String bookId;

    CheckBox read;

    boolean currentRead = false;
    ReadBooks bookRead;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        db = FirebaseFirestore.getInstance();
        userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        bookId = getIntent().getStringExtra("bookId");

        Log.d("le bookId reçu: ", "bookId: " + bookId);
        Button backButton = findViewById(R.id.btnBackToCatalog);

        image = findViewById(R.id.detailImage);
        title = findViewById(R.id.detailTitle);
        description = findViewById(R.id.detailDescription);
        bookRead =  (ReadBooks) getIntent().getSerializableExtra("bookRead");
        if(bookRead != null) {
            currentRead = bookRead.getRead();
            Log.d("valeur bookRead :" , "valeur de bookRead" + bookRead.getBookId());
        }
        else{
            Log.d("valeur bookRead :" , "valeur de bookRead " + null );
        }
        read = findViewById(R.id.readCheckbox);

        Log.d("currentRead :" , "valeur de currentRead" + currentRead);
        read.setChecked(currentRead);

        title.setText(getIntent().getStringExtra("title"));
        description.setText(getIntent().getStringExtra("description"));
        Glide.with(this).load(getIntent().getStringExtra("imageUrl")).into(image);

        backButton.setOnClickListener(v -> {
            Intent intent = new Intent(DetailActivity.this, CatalogActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish(); // ferme la vue actuelle proprement
        });

        read.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked != currentRead) {
                updateReadStatus(isChecked);
            }
        });
    }

    private void updateReadStatus(boolean newState){
        db.collection("user_media")
                .whereEqualTo("userId", userId)
                .whereEqualTo("bookId", bookId)
                .get()
                .addOnSuccessListener(snapshot -> {
                    if (!snapshot.isEmpty()) {
                        // 🔄 Met à jour le document existant
                        String docId = snapshot.getDocuments().get(0).getId();
                        db.collection("user_media").document(docId)
                                .update("read", newState)
                                .addOnSuccessListener(a -> {
                                    currentRead = newState;
                                    Toast.makeText(this, newState ? "📗 Marqué comme lu" : "📘 Marqué comme non lu", Toast.LENGTH_SHORT).show();
                                })
                                .addOnFailureListener(e -> Toast.makeText(this, "Erreur: " + e.getMessage(), Toast.LENGTH_SHORT).show());
                    } else {
                        ReadBooks newBook = new ReadBooks(null, bookId, userId, newState);
                        db.collection("user_media").add(newBook)
                                .addOnSuccessListener(a -> {
                                    currentRead = newState;
                                    Toast.makeText(this, "📗 Statut créé", Toast.LENGTH_SHORT).show();
                                })
                                .addOnFailureListener(e -> Toast.makeText(this, "Erreur: " + e.getMessage(), Toast.LENGTH_SHORT).show());
                    }
                })
                .addOnFailureListener(e -> Toast.makeText(this, "Erreur Firestore: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}

