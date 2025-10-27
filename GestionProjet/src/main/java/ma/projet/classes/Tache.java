package ma.projet.classes;


import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.*;


@Entity
@Table(name = "taches")
@NamedQueries({
        @NamedQuery(name = "Tache.prixSup",
                query = "select t from Tache t where t.prix > :minPrix"),
        @NamedQuery(name = "Tache.realiseesEntre",
                query = "select t from Tache t where t.dateDebutReelle >= :d1 and t.dateFinReelle <= :d2")
})
public class Tache {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String nom;
// Dates planifiées
@Column(name = "date_debut_plan")
private LocalDate dateDebutPlanifiee;
@Column(name = "date_fin_plan")
private LocalDate dateFinPlanifiee;


// Dates réelles
@Column(name = "date_debut_reel")
private LocalDate dateDebutReelle;
@Column(name = "date_fin_reel")
private LocalDate dateFinReelle;


private Double prix; // coût global de la tâche (DH)


@ManyToOne
@JoinColumn(name = "projet_id")
private Projet projet;


@OneToMany(mappedBy = "tache", cascade = CascadeType.ALL, orphanRemoval = true)
private Set<EmployeTache> affectations = new HashSet<>();


public Tache() {}


public Tache(String nom, LocalDate dateDebutPlanifiee, LocalDate dateFinPlanifiee,
             LocalDate dateDebutReelle, LocalDate dateFinReelle, Double prix, Projet projet) {
    this.nom = nom;
    this.dateDebutPlanifiee = dateDebutPlanifiee;
    this.dateFinPlanifiee = dateFinPlanifiee;
    this.dateDebutReelle = dateDebutReelle;
    this.dateFinReelle = dateFinReelle;
    this.prix = prix;
    this.projet = projet;
}


// Getters/Setters
public Long getId() { return id; }
public String getNom() { return nom; }
public void setNom(String nom) { this.nom = nom; }
public LocalDate getDateDebutPlanifiee() { return dateDebutPlanifiee; }
public void setDateDebutPlanifiee(LocalDate d) { this.dateDebutPlanifiee = d; }
public LocalDate getDateFinPlanifiee() { return dateFinPlanifiee; }
public void setDateFinPlanifiee(LocalDate d) { this.dateFinPlanifiee = d; }
public LocalDate getDateDebutReelle() { return dateDebutReelle; }
public void setDateDebutReelle(LocalDate d) { this.dateDebutReelle = d; }
public LocalDate getDateFinReelle() { return dateFinReelle; }
public void setDateFinReelle(LocalDate d) { this.dateFinReelle = d; }
public Double getPrix() { return prix; }
public void setPrix(Double prix) { this.prix = prix; }
public Projet getProjet() { return projet; }
public void setProjet(Projet projet) { this.projet = projet; }
public Set<EmployeTache> getAffectations() { return affectations; }
}