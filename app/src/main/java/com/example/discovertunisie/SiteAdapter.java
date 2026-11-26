package com.example.discovertunisie;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class SiteAdapter extends RecyclerView.Adapter<SiteAdapter.ViewHolder> {

    private List<site> tousLesSites;
    private List<site> sitesAffiches;

    public SiteAdapter(List<site> sites) {
        this.tousLesSites = sites;
        this.sitesAffiches = new ArrayList<>(sites);
    }

    public void filtrer(String texte, String gouvernorat, String categorie) {
        sitesAffiches.clear();
        for (site s : tousLesSites) {
            boolean okTexte = texte.isEmpty()
                    || s.getNom().toLowerCase().contains(texte.toLowerCase());
            boolean okGouv = gouvernorat.equals("Tous")
                    || s.getGouvernorat().equals(gouvernorat);
            boolean okCat = categorie.equals("Toutes")
                    || s.getCategorie().equals(categorie);
            if (okTexte && okGouv && okCat) {
                sitesAffiches.add(s);
            }
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_site, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        site s = sitesAffiches.get(position);
        holder.tvNom.setText(s.getNom());
        holder.tvInfo.setText(s.getGouvernorat() + " • " + s.getCategorie());

        holder.itemView.setOnClickListener(v -> {
            android.content.Intent intent =
                    new android.content.Intent(v.getContext(), DetailActivity.class);
            intent.putExtra("nom", s.getNom());
            intent.putExtra("description", s.getDescription());
            intent.putExtra("gouvernorat", s.getGouvernorat());
            intent.putExtra("categorie", s.getCategorie());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return sitesAffiches.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNom, tvInfo;
        ViewHolder(View itemView) {
            super(itemView);
            tvNom = itemView.findViewById(R.id.tvNom);
            tvInfo = itemView.findViewById(R.id.tvInfo);
        }
    }
}