package com.example.lab3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Scr2Activity extends AppCompatActivity {

    private TextView title, summary;
    private Button btnBackHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scr2);

        // Récupération des vues par leurs IDs (selon ton XML)
        title = findViewById(R.id.Title);
        summary = findViewById(R.id.Summary);
        btnBackHome = findViewById(R.id.btnBackHome);

        Intent intent = getIntent();

        String fullName = intent.getStringExtra("fullname");
        String email = intent.getStringExtra("email");
        String phone = intent.getStringExtra("phone");
        String city = intent.getStringExtra("city");


        String resume =
                "Nom complet : " + safe(fullName) +
                        "\nEmail : " + safe(email) +
                        "\nTéléphone : " + safe(phone) +
                        "\nVille : " + safe(city);


        summary.setText(resume);

        btnBackHome.setOnClickListener(v -> finish());
    }

    private String safe(String s) {
        return (s == null || s.trim().isEmpty()) ? "—" : s.trim();
    }
}
