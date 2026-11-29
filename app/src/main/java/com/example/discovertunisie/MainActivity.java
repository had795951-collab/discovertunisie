package com.example.discovertunisie;

import android.content.Intent;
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
import java.util.TreeSet;

public class MainActivity extends AppCompatActivity {

    private SiteAdapter adapter;
    private EditText etRecherche;
    private Spinner spinnerGouvernorat;
    private Spinner spinnerCategorie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        List<site> sites = SiteData.getSites();

        TreeSet<String> gouvernorats = new TreeSet<>();
        TreeSet<String> categories = new TreeSet<>();
        for (site s : sites) {
            gouvernorats.add(s.getGouvernorat());
            categories.add(s.getCategorie());
        }
        List<String> listeGouv = new ArrayList<>();
        listeGouv.add("Tous");
        listeGouv.addAll(gouvernorats);
        List<String> listeCat = new ArrayList<>();
        listeCat.add("Toutes");
        listeCat.addAll(categories);

        etRecherche = findViewById(R.id.etRecherche);
        spinnerGouvernorat = findViewById(R.id.spinnerGouvernorat);
        spinnerCategorie = findViewById(R.id.spinnerCategorie);

        spinnerGouvernorat.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, listeGouv));
        spinnerCategorie.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, listeCat));

        RecyclerView recycler = findViewById(R.id.recyclerSites);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new SiteAdapter(sites);
        recycler.setAdapter(adapter);

        etRecherche.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }
            @Override
            public void afterTextChanged(Editable s) {
                appliquerFiltre();
            }
        });

        AdapterView.OnItemSelectedListener ecouteur = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                appliquerFiltre();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        };
        spinnerGouvernorat.setOnItemSelectedListener(ecouteur);
        spinnerCategorie.setOnItemSelectedListener(ecouteur);

        findViewById(R.id.btnCarte).setOnClickListener(v ->
                startActivity(new Intent(this, MapActivity.class)));
        findViewById(R.id.btnFavoris).setOnClickListener(v ->
                startActivity(new Intent(this, FavorisActivity.class)));
        findViewById(R.id.btnParcours).setOnClickListener(v ->
                startActivity(new Intent(this, ParcoursActivity.class)));
    }

    private void appliquerFiltre() {
        adapter.filtrer(
                etRecherche.getText().toString(),
                spinnerGouvernorat.getSelectedItem().toString(),
                spinnerCategorie.getSelectedItem().toString());
    }
}