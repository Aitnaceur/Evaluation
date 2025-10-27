package com.example.classes;

import jakarta.persistence.*;


@Entity
@Table(name = "produit")
@NamedQuery(name = "Produit.prixSup", query = "from Produit p where p.prix > :minPrix")
public class Produit {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false, unique = true)
    private String reference;


    @Column(nullable = false)
    private double prix;


    @ManyToOne(optional = false)
    private Categorie categorie;


    public Produit() {}
    public Produit(String reference, double prix, Categorie categorie) {
        this.reference = reference; this.prix = prix; this.categorie = categorie;
    }


    // Getters/Setters
    public Long getId() { return id; }
    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }
    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }
    public Categorie getCategorie() { return categorie; }
    public void setCategorie(Categorie categorie) { this.categorie = categorie; }
}