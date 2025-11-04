package com.example.styczen2025_2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText edtNumer;
    Button btnZatwierdz, btnWlacz;
    TextView txtWynik, txtOdkurzacz;
    boolean wlaczony = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNumer = findViewById(R.id.edtNumer);
        btnZatwierdz = findViewById(R.id.btnZatwierdz);
        btnWlacz = findViewById(R.id.btnWlacz);
        txtWynik = findViewById(R.id.txtWynik);
        txtOdkurzacz = findViewById(R.id.txtOdkurzacz);

// Obsługa pralki
        btnZatwierdz.setOnClickListener(v -> {
            String wartosc = edtNumer.getText().toString();
            if (!wartosc.isEmpty()) {
                try {
                    int n = Integer.parseInt(wartosc);
                    if (n >= 1 && n <= 12) {
                        txtWynik.setText("Numer prania: " + n);
                    } else {
                        txtWynik.setText("Numer prania: nie podano");
                    }
                } catch (NumberFormatException e) {
                    txtWynik.setText("Numer prania: nie podano");
                }
            } else {
                txtWynik.setText("Numer prania: nie podano");
            }
        });

// Obsługa odkurzacza
        btnWlacz.setOnClickListener(v -> {
            wlaczony = !wlaczony;
            if (wlaczony) {
                btnWlacz.setText("Wyłącz");
                txtOdkurzacz.setText("Odkurzacz włączony");
            } else {
                btnWlacz.setText("Włącz");
                txtOdkurzacz.setText("Odkurzacz wyłączony");
            }
        });
    }
}