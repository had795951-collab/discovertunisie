package com.example.discovertunisie;
import org.osmdroid.tileprovider.tilesource.XYTileSource;
import android.graphics.Color;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.BoundingBox;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.Polyline;
import java.util.ArrayList;
import java.util.List;

public class MapActivity extends AppCompatActivity {

    private MapView map;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Configuration.getInstance().load(getApplicationContext(),
                getSharedPreferences("osm", MODE_PRIVATE));
        Configuration.getInstance().setUserAgentValue(getPackageName() + "/1.0");
        setContentView(R.layout.activity_map);

        map = findViewById(R.id.map);
        map.setTileSource(new XYTileSource("OpenTopoMap", 0, 17, 256, ".png",
                new String[]{"https://a.tile.opentopomap.org/",
                        "https://b.tile.opentopomap.org/",
                        "https://c.tile.opentopomap.org/"}, "© OpenTopoMap"));
        map.setMultiTouchControls(true);
        map.getController().setZoom(6.5);
        map.getController().setCenter(new GeoPoint(34.0, 9.5));

        ArrayList<String> choisis = getIntent().getStringArrayListExtra("sites_parcours");
        boolean modeParcours = choisis != null && !choisis.isEmpty();

        List<GeoPoint> points = new ArrayList<>();
        for (site s : SiteData.getSites()) {
            if (modeParcours && !choisis.contains(s.getNom())) {
                continue;
            }
            GeoPoint p = new GeoPoint(s.getLatitude(), s.getLongitude());
            Marker m = new Marker(map);
            m.setPosition(p);
            m.setTitle(s.getNom());
            m.setSnippet(s.getGouvernorat() + " • " + s.getCategorie());
            map.getOverlays().add(m);
            points.add(p);
        }

        if (modeParcours && points.size() > 1) {
            Polyline ligne = new Polyline();
            ligne.setPoints(points);
            ligne.getOutlinePaint().setColor(Color.BLUE);
            ligne.getOutlinePaint().setStrokeWidth(8f);
            map.getOverlays().add(ligne);
            map.post(() -> map.zoomToBoundingBox(
                    BoundingBox.fromGeoPoints(points), true, 100));
        } else if (modeParcours && points.size() == 1) {
            map.getController().setZoom(12.0);
            map.getController().setCenter(points.get(0));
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