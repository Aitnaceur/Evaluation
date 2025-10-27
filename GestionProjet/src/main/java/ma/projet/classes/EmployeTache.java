package ma.projet.classes;


import jakarta.persistence.*;


@Entity
@Table(name = "employe_tache")
public class EmployeTache {
    @EmbeddedId
    private EmployeTacheId id = new EmployeTacheId();


    @ManyToOne @MapsId("employeId")
    @JoinColumn(name = "employe_id")
    private Employe employe;


    @ManyToOne @MapsId("tacheId")
    @JoinColumn(name = "tache_id")
    private Tache tache;


    @Column(name = "heures")
    private Double heures; // nombre d'heures effectuées


    public EmployeTache() {}
    public EmployeTache(Employe employe, Tache tache, Double heures) {
        this.employe = employe;
        this.tache = tache;
        this.heures = heures;
        this.id = new EmployeTacheId(employe.getId(), tache.getId());
    }


    // Getters/Setters
    public EmployeTacheId getId() { return id; }
    public Employe getEmploye() { return employe; }
    public void setEmploye(Employe employe) { this.employe = employe; }
    public Tache getTache() { return tache; }
    public void setTache(Tache tache) { this.tache = tache; }
    public Double getHeures() { return heures; }
    public void setHeures(Double heures) { this.heures = heures; }
}