package com.example.discovertunisie;

import java.util.ArrayList;
import java.util.List;

public class SiteData {
    public static List<site> getSites() {
        List<site> sites = new ArrayList<>();
        sites.add(new site("Amphithéâtre d'El Jem", "Un des plus grands amphithéâtres romains.",
                "Mahdia", "Historique", 35.2964, 10.7066));
        sites.add(new site("Sidi Bou Saïd", "Village blanc et bleu face à la mer.",
                "Tunis", "Culturel", 36.8702, 10.3416));
        sites.add(new site("Île de Djerba", "Plages, souks et artisanat.",
                "Médenine", "Plage", 33.8076, 10.8451));
        return sites;
    }
}