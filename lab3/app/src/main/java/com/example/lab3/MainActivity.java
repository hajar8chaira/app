package com.example.lab3;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText fullName, emailAdd, phNumber, city;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        fullName     = findViewById(R.id.fullName);
        emailAdd = findViewById(R.id.email);
        phNumber  = findViewById(R.id.phone);
        city         = findViewById(R.id.city);
        btnSubmit    = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> {

            String sFullName = fullName.getText().toString().trim();
            String sEmail    = emailAdd.getText().toString().trim();
            String sPhone    = phNumber.getText().toString().trim();
            String sCity     = city.getText().toString().trim();


            if (sFullName.isEmpty() || sEmail.isEmpty()) {
                Toast.makeText(this, "Nom complet et Email sont obligatoires.", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(sEmail).matches()) {
                Toast.makeText(this, "Email invalide.", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent i = new Intent(MainActivity.this, Scr2Activity.class);

            i.putExtra("fullname", sFullName);
            i.putExtra("email", sEmail);
            i.putExtra("phone", sPhone);
            i.putExtra("city", sCity);

            startActivity(i);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        fullName.setText("");
        emailAdd.setText("");
        phNumber.setText("");
        city.setText("");
    }
}
