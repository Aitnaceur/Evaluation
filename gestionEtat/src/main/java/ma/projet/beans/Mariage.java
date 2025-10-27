package ma.projet.beans;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "mariage")
@SqlResultSetMapping(name = "Mapping.Int",
        columns = @ColumnResult(name = "total", type = Integer.class))
@NamedNativeQuery(name = "Femme.childrenCountBetweenDates",
        query = "SELECT COALESCE(SUM(m.nbr_enfant),0) AS total FROM mariage m " +
                "WHERE m.femme_id = :femmeId AND m.date_debut BETWEEN :d1 AND :d2",
        resultSetMapping = "Mapping.Int")
public class Mariage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "homme_id")
    private Homme homme;

    @ManyToOne(optional = false)
    @JoinColumn(name = "femme_id")
    private Femme femme;

    @Column(name = "date_debut")
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin; // null = en cours

    @Column(name = "nbr_enfant")
    private int nbrEnfant;

    // Getters/Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Homme getHomme() { return homme; }
    public void setHomme(Homme homme) { this.homme = homme; }

    public Femme getFemme() { return femme; }
    public void setFemme(Femme femme) { this.femme = femme; }

    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }

    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }

    public int getNbrEnfant() { return nbrEnfant; }
    public void setNbrEnfant(int nbrEnfant) { this.nbrEnfant = nbrEnfant; }

    public boolean estEnCours() { return dateFin == null; }
}