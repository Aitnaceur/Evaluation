package com.example.classes;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.*;


@Entity
@Table(name = "commande")
public class Commande {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "date_commande", nullable = false)
    private LocalDate date; // "date" dans le diagramme


    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<LigneCommandeProduit> lignes = new HashSet<>();


    public Commande() {}
    public Commande(LocalDate date) { this.date = date; }


    // Getters/Setters
    public Long getId() { return id; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public Set<LigneCommandeProduit> getLignes() { return lignes; }
}