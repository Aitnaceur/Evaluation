package com.example.classes;

import jakarta.persistence.*;


@Entity
@Table(name = "ligne_commande_produit")
public class LigneCommandeProduit {
    @EmbeddedId
    private LigneCommandeProduitId id = new LigneCommandeProduitId();


    @ManyToOne(optional = false) @MapsId("commandeId")
    private Commande commande;


    @ManyToOne(optional = false) @MapsId("produitId")
    private Produit produit;


    @Column(nullable = false)
    private int quantite;


    public LigneCommandeProduit() {}
    public LigneCommandeProduit(Commande commande, Produit produit, int quantite) {
        this.commande = commande; this.produit = produit; this.quantite = quantite;
        this.id = new LigneCommandeProduitId(commande.getId(), produit.getId());
    }


    @PrePersist @PreUpdate
    private void syncIds() {
        if (commande != null && produit != null)
            this.id = new LigneCommandeProduitId(commande.getId(), produit.getId());
    }


    // Getters/Setters
    public LigneCommandeProduitId getId() { return id; }
    public Commande getCommande() { return commande; }
    public Produit getProduit() { return produit; }
    public int getQuantite() { return quantite; }
    public void setCommande(Commande c) { this.commande = c; }
    public void setProduit(Produit p) { this.produit = p; }
    public void setQuantite(int q) { this.quantite = q; }
}