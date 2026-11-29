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
        sites.add(new site("Carthage", "Ancienne cité punique puis romaine, classée à l'UNESCO, avec les thermes d'Antonin et le tophet.", "Tunis", "Historique", 36.8528, 10.3233));
        sites.add(new site("Médina de Tunis", "Cœur historique de la capitale avec ses souks, mosquées et ruelles, classé à l'UNESCO.", "Tunis", "Culturel", 36.7986, 10.1706));
        sites.add(new site("Grande Mosquée de Kairouan", "L'une des plus anciennes mosquées du monde musulman, fondée par Okba Ibn Nafi.", "Kairouan", "Historique", 35.6817, 10.1033));
        sites.add(new site("Dougga", "Site romain exceptionnellement bien conservé, avec son théâtre et le Capitole.", "Béja", "Historique", 36.4231, 9.2194));
        sites.add(new site("Hammamet", "Station balnéaire réputée pour ses plages de sable fin et sa médina.", "Nabeul", "Plage", 36.4000, 10.6167));
        sites.add(new site("Médina de Sousse", "Médina fortifiée avec le ribat et la Grande Mosquée, classée à l'UNESCO.", "Sousse", "Culturel", 35.8256, 10.6411));
        sites.add(new site("Tabarka", "Ville côtière du nord-ouest, connue pour ses plages, ses fonds marins et son fort génois.", "Jendouba", "Plage", 36.9544, 8.7580));
        sites.add(new site("Oasis de Tozeur", "Grande palmeraie du sud tunisien, avec ses jardins, sa médina en briques jaunes et ses sources.", "Tozeur", "Nature", 33.9197, 8.1335));
        sites.add(new site("Piscines romaines de Gafsa", "Bassins antiques alimentés par des sources chaudes, au cœur de la ville et de sa kasbah.", "Gafsa", "Historique", 34.4258, 8.7845));
        return sites;
    }
}