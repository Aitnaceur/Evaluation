package ma.projet.classes;


import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.*;


@Entity
@Table(name = "projets")
public class Projet {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String nom;


    @Column(name = "date_debut")
    private LocalDate dateDebut;


    @ManyToOne
    @JoinColumn(name = "manager_id")
    private Employe manager; // employé qui gère le projet


    @OneToMany(mappedBy = "projet", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Tache> taches = new ArrayList<>();


    public Projet() {}
    public Projet(String nom, LocalDate dateDebut, Employe manager) {
        this.nom = nom; this.dateDebut = dateDebut; this.manager = manager;
    }


    // Getters/Setters
    public Long getId() { return id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public Employe getManager() { return manager; }
    public void setManager(Employe manager) { this.manager = manager; }
    public List<Tache> getTaches() { return taches; }
}