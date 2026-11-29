package com.example.discovertunisie;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private SiteAdapter adapter;
    private EditText etRecherche;
    private Spinner spinnerGouvernorat, spinnerCategorie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        List<site> sites = new ArrayList<>();
        sites.add(new site("Amphithéâtre d'El Jem", "Un des plus grands amphithéâtres romains.",
                "Mahdia", "Historique", 35.2964, 10.7066));
        sites.add(new site("Sidi Bou Saïd", "Village blanc et bleu face à la mer.",
                "Tunis", "Culturel", 36.8702, 10.3416));
        sites.add(new site("Île de Djerba", "Plages, souks et artisanat.",
                "Médenine", "Plage", 33.8076, 10.8451));

        RecyclerView recycler = findViewById(R.id.recyclerSites);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new SiteAdapter(sites);
        recycler.setAdapter(adapter);

        etRecherche = findViewById(R.id.etRecherche);
        spinnerGouvernorat = findViewById(R.id.spinnerGouvernorat);
        spinnerCategorie = findViewById(R.id.spinnerCategorie);

        findViewById(R.id.btnCarte).setOnClickListener(v ->
                startActivity(new android.content.Intent(this, MapActivity.class)));
        findViewById(R.id.btnParcours).setOnClickListener(v ->
                startActivity(new Intent(this, ParcoursActivity.class)));
        List<String> gouvernorats = new ArrayList<>();
        gouvernorats.add("Tous");
        List<String> categories = new ArrayList<>();
        categories.add("Toutes");
        for (site s : sites) {
            if (!gouvernorats.contains(s.getGouvernorat())) gouvernorats.add(s.getGouvernorat());
            if (!categories.contains(s.getCategorie())) categories.add(s.getCategorie());
        }
        spinnerGouvernorat.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, gouvernorats));
        spinnerCategorie.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, categories));


        etRecherche.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            @Override public void onTextChanged(CharSequence s, int a, int b, int c) { appliquerFiltre(); }
            @Override public void afterTextChanged(Editable s) {}
        });

        AdapterView.OnItemSelectedListener listener = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                appliquerFiltre();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        };
        spinnerGouvernorat.setOnItemSelectedListener(listener);
        spinnerCategorie.setOnItemSelectedListener(listener);
        findViewById(R.id.btnFavoris).setOnClickListener(v ->
                startActivity(new android.content.Intent(this, FavorisActivity.class)));
    }

    private void appliquerFiltre() {
        adapter.filtrer(
                etRecherche.getText().toString().trim(),
                spinnerGouvernorat.getSelectedItem().toString(),
                spinnerCategorie.getSelectedItem().toString());
    }
}