package com.example.discovertunisie;

import java.util.ArrayList;
import java.util.List;

public class Parcours {
    private String nom;
    private List<site> sites = new ArrayList<>();

    public Parcours(String nom) { this.nom = nom; }

    public String getNom() { return nom; }
    public List<site> getSites() { return sites; }
    public void ajouterSite(site s) { sites.add(s); }
}
