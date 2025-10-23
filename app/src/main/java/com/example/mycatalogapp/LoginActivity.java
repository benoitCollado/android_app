package com.example.mycatalogapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import com.google.firebase.auth.FirebaseAuth;

public class LoginActivity extends AppCompatActivity {

    EditText email, password;
    Button loginBtn, registerBtn;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        loginBtn = findViewById(R.id.loginBtn);
        registerBtn = findViewById(R.id.registerBtn);
        auth = FirebaseAuth.getInstance();

        loginBtn.setOnClickListener(v -> login());
        registerBtn.setOnClickListener(v -> register());
    }

    void login() {
        if(!email.getText().toString().isEmpty() || !password.getText().toString().isEmpty()){
        auth.signInWithEmailAndPassword(email.getText().toString(), password.getText().toString())
                .addOnSuccessListener(a -> {

                    startActivity(new Intent(this, CatalogActivity.class));
                    finish();
                })
                .addOnFailureListener(e -> Toast.makeText(this, "Erreur: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        }else{
            Toast.makeText(this, "Veuillez entrer un email ou un mot de passe", Toast.LENGTH_SHORT).show();
        }
    }

    void register() {
        if (!email.getText().toString().isEmpty() || !password.getText().toString().isEmpty()) {
            auth.createUserWithEmailAndPassword(email.getText().toString(), password.getText().toString())
                    .addOnSuccessListener(a -> {
                        startActivity(new Intent(this, CatalogActivity.class));
                        finish();
                    })
                    .addOnFailureListener(e -> Toast.makeText(this, "Erreur: " + e.getMessage(), Toast.LENGTH_SHORT).show());

        }else{
            Toast.makeText(this, "Veuillez entrer un email ou un mot de passe", Toast.LENGTH_SHORT).show();
        }
    }
}

