package ma.projet.classes;


import jakarta.persistence.*;
import java.util.*;


@Entity
@Table(name = "employes")
public class Employe {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String nom;
    private String prenom;
    private String email;


    @Column(name = "taux_horaire")
    private Double tauxHoraire; // DH/heure


    @OneToMany(mappedBy = "manager")
    private List<Projet> projetsGeres = new ArrayList<>();


    @OneToMany(mappedBy = "employe", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<EmployeTache> affectations = new HashSet<>();


    public Employe() {}
    public Employe(String nom, String prenom, String email, Double tauxHoraire) {
        this.nom = nom; this.prenom = prenom; this.email = email; this.tauxHoraire = tauxHoraire;
    }


    // Getters/Setters
    public Long getId() { return id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Double getTauxHoraire() { return tauxHoraire; }
    public void setTauxHoraire(Double tauxHoraire) { this.tauxHoraire = tauxHoraire; }
    public List<Projet> getProjetsGeres() { return projetsGeres; }
    public Set<EmployeTache> getAffectations() { return affectations; }
}