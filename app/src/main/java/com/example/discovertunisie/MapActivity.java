package com.example.discovertunisie;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

public class MapActivity extends AppCompatActivity {

    private MapView map;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Configuration.getInstance().load(getApplicationContext(),
                getSharedPreferences("osmdroid", MODE_PRIVATE));
        Configuration.getInstance().setUserAgentValue("DiscoverTunisie-ISAEG-StudentProject/1.0");
        setContentView(R.layout.activity_map);

        map = findViewById(R.id.map);
        map.setTileSource(TileSourceFactory.OpenTopo);
        map.setMultiTouchControls(true);
        map.getController().setZoom(6.5);
        map.getController().setCenter(new GeoPoint(34.0, 9.5));

        for (site s : SiteData.getSites()) {
            Marker m = new Marker(map);
            m.setPosition(new GeoPoint(s.getLatitude(), s.getLongitude()));
            m.setTitle(s.getNom());
            m.setSnippet(s.getGouvernorat() + " • " + s.getCategorie());
            map.getOverlays().add(m);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        map.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        map.onPause();
    }
}