package com.example.discovertunisie;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FavorisActivity extends AppCompatActivity {

    private RecyclerView recycler;
    private TextView tvVide;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favoris);
        recycler = findViewById(R.id.recyclerFavoris);
        tvVide = findViewById(R.id.tvVide);
        recycler.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    protected void onResume() {
        super.onResume();
        SharedPreferences prefs = getSharedPreferences("favoris", MODE_PRIVATE);
        Set<String> noms = new HashSet<>(prefs.getStringSet("noms", new HashSet<>()));

        List<site> favoris = new ArrayList<>();
        for (site s : SiteData.getSites()) {
            if (noms.contains(s.getNom())) favoris.add(s);
        }

        tvVide.setVisibility(favoris.isEmpty() ? View.VISIBLE : View.GONE);
        recycler.setAdapter(new SiteAdapter(favoris));
    }
}