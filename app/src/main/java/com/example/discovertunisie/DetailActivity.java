package com.example.discovertunisie;
import android.content.Intent;
import java.util.ArrayList;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.HashSet;
import java.util.Set;

public class DetailActivity extends AppCompatActivity {

    private String nom;
    private Button btnFavori;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        nom = getIntent().getStringExtra("nom");
        String description = getIntent().getStringExtra("description");
        String gouvernorat = getIntent().getStringExtra("gouvernorat");
        String categorie = getIntent().getStringExtra("categorie");

        ((TextView) findViewById(R.id.tvDetailNom)).setText(nom);
        ((TextView) findViewById(R.id.tvDetailInfo)).setText(gouvernorat + " • " + categorie);
        ((TextView) findViewById(R.id.tvDetailDescription)).setText(description);

        btnFavori = findViewById(R.id.btnFavori);
        majBouton();
        btnFavori.setOnClickListener(v -> basculerFavori());
        findViewById(R.id.btnVoirCarte).setOnClickListener(v -> {
            ArrayList<String> liste = new ArrayList<>();
            liste.add(getIntent().getStringExtra("nom"));
            Intent intent = new Intent(this, MapActivity.class);
            intent.putStringArrayListExtra("sites_parcours", liste);
            startActivity(intent);
        });
    }

    private Set<String> lireFavoris() {
        SharedPreferences prefs = getSharedPreferences("favoris", MODE_PRIVATE);
        return new HashSet<>(prefs.getStringSet("noms", new HashSet<>()));
    }

    private void basculerFavori() {
        Set<String> favoris = lireFavoris();
        if (favoris.contains(nom)) {
            favoris.remove(nom);
        } else {
            favoris.add(nom);
        }
        getSharedPreferences("favoris", MODE_PRIVATE)
                .edit().putStringSet("noms", favoris).apply();
        majBouton();
    }

    private void majBouton() {
        btnFavori.setText(lireFavoris().contains(nom)
                ? "Retirer des favoris" : "Ajouter aux favoris");
    }
}