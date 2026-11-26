package com.example.discovertunisie;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        String nom = getIntent().getStringExtra("nom");
        String description = getIntent().getStringExtra("description");
        String gouvernorat = getIntent().getStringExtra("gouvernorat");
        String categorie = getIntent().getStringExtra("categorie");

        TextView tvNom = findViewById(R.id.tvDetailNom);
        TextView tvInfo = findViewById(R.id.tvDetailInfo);
        TextView tvDescription = findViewById(R.id.tvDetailDescription);

        tvNom.setText(nom);
        tvInfo.setText(gouvernorat + " • " + categorie);
        tvDescription.setText(description);
    }
}