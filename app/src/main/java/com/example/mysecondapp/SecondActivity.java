package com.example.mysecondapp;

import android.os.Bundle;
import android.app.DatePickerDialog;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import android.content.Intent;
import android.net.Uri;
import android.widget.ImageView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {
    // Retinem fotografia selectata
    private Uri imagineSelectata;
    // Deschidem galeria pentru selectarea fotografiei
    private ActivityResultLauncher<String> galerieLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.GetContent(),
                    uri -> {
                        if (uri != null) {
                            imagineSelectata = uri;

                            ImageView imageFoto = findViewById(R.id.imageFoto);
                            imageFoto.setImageURI(uri);
                        }
                    }
            );
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        // Gasim zona fotografiei
        ImageView imageFoto = findViewById(R.id.imageFoto);

// Deschidem galeria la apasarea fotografiei
        imageFoto.setOnClickListener(v -> {
            galerieLauncher.launch("image/*");
        });

        // Gasim campul pentru data nasterii din XML
        EditText editDataNasterii = findViewById(R.id.editDataNasterii);

// Deschidem calendarul cand utilizatorul apasa pe camp
        editDataNasterii.setOnClickListener(v -> {

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    SecondActivity.this,
                    (view, year, month, dayOfMonth) -> {

                        String data = dayOfMonth + "/" + (month + 1) + "/" + year;
                        editDataNasterii.setText(data);

                    },
                    2000, 0, 1
            );

            datePickerDialog.show();
        });

        // Gasim lista de studii din XML
        Spinner spinnerStudii = findViewById(R.id.spinnerStudii);

// Cream lista cu optiunile de studii
        String[] studii = {
                "Studii medii",
                "Colegiu",
                "Licență",
                "Master",
                "Doctorat"
        };

// Cream adaptorul pentru Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                studii
        );

// Stabilim cum apar optiunile cand deschidem lista
        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

// Legam adaptorul de Spinner
        spinnerStudii.setAdapter(adapter);

        // Gasim butonul din XML
        Button buttonAfiseaza = findViewById(R.id.buttonAfiseaza);

// Ce facem cand apasam butonul
        buttonAfiseaza.setOnClickListener(v -> {

            // Citim numele
            EditText editNume = findViewById(R.id.editNume);
            String nume = editNume.getText().toString();

            // Citim prenumele
            EditText editPrenume = findViewById(R.id.editPrenume);
            String prenume = editPrenume.getText().toString();

            // Citim data nasterii
            String dataNasterii = editDataNasterii.getText().toString();

            // Citim studiile selectate din Spinner
            String studiiSelectate = spinnerStudii.getSelectedItem().toString();

            // Gasim grupul pentru gen
            RadioGroup radioGroupGen = findViewById(R.id.radioGroupGen);

// Aflam care RadioButton este selectat
            int idGen = radioGroupGen.getCheckedRadioButtonId();

// Gasim RadioButton-ul selectat
            RadioButton radioGen = findViewById(idGen);

// Citim textul lui
            String gen = radioGen.getText().toString();

            // Gasim grupul pentru specialitate
            RadioGroup radioGroupSpecialitate = findViewById(R.id.radioGroupSpecialitate);

// Aflam care RadioButton este selectat
            int idSpecialitate = radioGroupSpecialitate.getCheckedRadioButtonId();

// Gasim RadioButton-ul selectat
            RadioButton radioSpecialitate = findViewById(idSpecialitate);

// Citim textul lui
            String specialitate = radioSpecialitate.getText().toString();

            // Cream Intent pentru a deschide a treia activitate
            Intent intent = new Intent(SecondActivity.this, ThirdActivity.class);

// Transmitem datele formularului
            intent.putExtra("nume", nume);
            intent.putExtra("prenume", prenume);
            intent.putExtra("dataNasterii", dataNasterii);
            intent.putExtra("studii", studiiSelectate);
            intent.putExtra("gen", gen);
            intent.putExtra("specialitate", specialitate);

            // Transmitem fotografia selectata
            if (imagineSelectata != null) {
                intent.putExtra("imagine", imagineSelectata.toString());
            }

// Deschidem a treia activitate
            startActivity(intent);

        });

    }

}