package com.example.discovertunisie;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import android.content.Intent;
public class ParcoursActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_parcours);

        List<site> sites = SiteData.getSites();
        List<String> noms = new ArrayList<>();
        for (site s : sites) {
            noms.add(s.getNom() + " (" + s.getGouvernorat() + ")");
        }

        ListView liste = findViewById(R.id.listeSites);
        TextView tvResultat = findViewById(R.id.tvResultat);
        liste.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);
        liste.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_multiple_choice, noms));

        findViewById(R.id.btnCreer).setOnClickListener(v -> {
            Parcours p = new Parcours("Mon parcours");
            for (int i = 0; i < sites.size(); i++) {
                if (liste.isItemChecked(i)) {
                    p.ajouterSite(sites.get(i));
                }
            }
            if (p.getSites().isEmpty()) {
                tvResultat.setText("Choisissez au moins un site");
                return;
            }
            StringBuilder sb = new StringBuilder("Étapes :\n");
            int n = 1;
            for (site s : p.getSites()) {
                sb.append(n++).append(". ").append(s.getNom()).append("\n");
            }
            tvResultat.setText(sb.toString());
        });
        findViewById(R.id.btnCarteParcours).setOnClickListener(v -> {
            ArrayList<String> choisis = new ArrayList<>();
            for (int i = 0; i < sites.size(); i++) {
                if (liste.isItemChecked(i)) {
                    choisis.add(sites.get(i).getNom());
                }
            }
            if (choisis.isEmpty()) {
                tvResultat.setText("Choisissez au moins un site");
                return;
            }
            Intent intent = new Intent(this, MapActivity.class);
            intent.putStringArrayListExtra("sites_parcours", choisis);
            startActivity(intent);
        });
    }

}
