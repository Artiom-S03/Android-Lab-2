package com.example.mysecondapp;

import android.os.Bundle;
import android.content.Intent;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import android.net.Uri;
import android.widget.ImageView;
import android.widget.Button;

public class ThirdActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        // Buton pentru revenirea la formular
        Button buttonInapoi = findViewById(R.id.buttonInapoi);

        buttonInapoi.setOnClickListener(v -> {
            finish();
        });

        // Gasim zona fotografiei
        ImageView imageRezultat = findViewById(R.id.imageRezultat);

// Primim adresa fotografiei
        String imagine = getIntent().getStringExtra("imagine");

// Afisam fotografia daca a fost selectata
        if (imagine != null) {
            imageRezultat.setImageURI(Uri.parse(imagine));
        }

        // Gasim zona unde vom afisa datele
        TextView textDate = findViewById(R.id.textDate);

        // Primim datele transmise din SecondActivity
        Intent intent = getIntent();

        String nume = intent.getStringExtra("nume");
        String prenume = intent.getStringExtra("prenume");
        String dataNasterii = intent.getStringExtra("dataNasterii");
        String studii = intent.getStringExtra("studii");
        String gen = intent.getStringExtra("gen");
        String specialitate = intent.getStringExtra("specialitate");

        // Construim textul pentru afisare
        String rezultat =
                "Nume: " + nume + "\n\n" +
                        "Prenume: " + prenume + "\n\n" +
                        "Data nasterii: " + dataNasterii + "\n\n" +
                        "Studii: " + studii + "\n\n" +
                        "Gen: " + gen + "\n\n" +
                        "Specialitate: " + specialitate;

        // Afisam datele
        textDate.setText(rezultat);
    }
}