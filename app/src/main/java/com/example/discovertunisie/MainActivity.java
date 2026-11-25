package com.example.discovertunisie;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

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
        recycler.setAdapter(new SiteAdapter(sites));
    }
}