package ma.projet.beans;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "femme")
@NamedQuery(name = "Femme.marriedAtLeastTwice",
        query = "SELECT f FROM Femme f JOIN f.mariages m GROUP BY f HAVING COUNT(m) >= 2")
public class Femme extends Personne {
    @OneToMany(mappedBy = "femme", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Mariage> mariages = new ArrayList<>();

    public List<Mariage> getMariages() { return mariages; }
    public void setMariages(List<Mariage> mariages) { this.mariages = mariages; }
}