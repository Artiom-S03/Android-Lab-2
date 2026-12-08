package com.example.mysecondapp;

import android.os.Bundle;
// Importam
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.Intent;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Gasim campurile Utilizator, Parola si butonul LOGIN din XML
        EditText editUser = findViewById(R.id.editUser);
        EditText editPass = findViewById(R.id.editPass);
        Button buttonLogin = findViewById(R.id.buttonLogin);

        // Datele corecte pentru autentificare
        String userCorect = "admin";
        String parolaCorecta = "1234";

        // Ce face cand este apasat LOGIN
        buttonLogin.setOnClickListener(v -> {

            // Citim utilizatorul si parola introduse
            String user = editUser.getText().toString();
            String parola = editPass.getText().toString();

            // Verificam daca utilizatorul si parola sunt corecte
            if (user.equals(userCorect) && parola.equals(parolaCorecta)) {

                // Afisam mesaj
                Toast.makeText(MainActivity.this,
                        "Autentificare reusita!",
                        Toast.LENGTH_SHORT).show();

                // Deschidem a doua activitate daca datele sunt corecte
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                startActivity(intent);

            } else {

                Toast.makeText(MainActivity.this,
                        "Utilizator sau parola incorecta!",
                        Toast.LENGTH_SHORT).show();
            }

        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}