package ma.projet.beans;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "homme")
public class Homme extends Personne {
    @OneToMany(mappedBy = "homme", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Mariage> mariages = new ArrayList<>();

    public List<Mariage> getMariages() { return mariages; }
    public void setMariages(List<Mariage> mariages) { this.mariages = mariages; }
}