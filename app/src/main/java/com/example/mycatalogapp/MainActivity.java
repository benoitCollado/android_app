package com.example.mycatalogapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

        if (user != null) {
            // 🔹 Utilisateur déjà connecté → aller au catalogue
            startActivity(new Intent(this, CatalogActivity.class));
        } else {
            // 🔸 Pas connecté → aller à la page de login
            startActivity(new Intent(this, LoginActivity.class));
        }

        finish(); // Ferme MainActivity pour ne pas y revenir avec le bouton "Retour"
    }
}
