package ma.projet.test;

import ma.projet.classes.*;
import ma.projet.service.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class App {
    private static final Locale FR = Locale.FRENCH;

    public static void main(String[] args) {
        EmployeService employeService = new EmployeService();
        ProjetService projetService = new ProjetService();
        TacheService tacheService = new TacheService();
        EmployeTacheService employeTacheService = new EmployeTacheService();

        // --- Jeu de test ---
        Employe chef = employeService.save(new Employe("Dupont", "Jean", "jean.dupont@ex.com", 200.0));
        Employe dev  = employeService.save(new Employe("Martin", "Ali", "ali.martin@ex.com", 120.0));

        Projet p = projetService.save(new Projet("Gestion de stock", LocalDate.of(2013, 1, 14), chef));

        Tache t1 = tacheService.save(new Tache(
                "Analyse",
                LocalDate.of(2013,2,1), LocalDate.of(2013,2,28),
                LocalDate.of(2013,2,10), LocalDate.of(2013,2,20),
                1500.0, p));
        Tache t2 = tacheService.save(new Tache(
                "Conception",
                LocalDate.of(2013,3,1), LocalDate.of(2013,3,31),
                LocalDate.of(2013,3,10), LocalDate.of(2013,3,15),
                1200.0, p));
        Tache t3 = tacheService.save(new Tache(
                "Développement",
                LocalDate.of(2013,4,1), LocalDate.of(2013,4,30),
                LocalDate.of(2013,4,10), LocalDate.of(2013,4,25),
                5000.0, p));

        // Affectations (exemple)
        employeTacheService.affecter(dev, t1, 30);
        employeTacheService.affecter(dev, t2, 20);
        employeTacheService.affecter(dev, t3, 80);

        // --- Affichages demandés ---
        afficherProjetEtTachesRealisees(p.getId(), projetService);
        System.out.println();

        System.out.println("Tâches (prix > 1000 DH):");
        tacheService.getTachesPrixSup(1000).forEach(t ->
                System.out.printf("- (%d) %s  %.2f DH\n", t.getId(), t.getNom(), t.getPrix()));
        System.out.println();

        System.out.println("Tâches réalisées entre 01/03/2013 et 30/04/2013:");
        tacheService.getTachesRealiseesEntre(LocalDate.of(2013,3,1), LocalDate.of(2013,4,30))
                .forEach(t -> System.out.printf("- (%d) %s  [%s -> %s]\n",
                        t.getId(), t.getNom(),
                        fmt(t.getDateDebutReelle()), fmt(t.getDateFinReelle())));
        System.out.println();

        System.out.println("Tâches réalisées par l'employé DEV (" + dev.getId() + "):");
        employeService.getTachesRealiseesParEmploye(dev.getId())
                .forEach(t -> System.out.printf("- (%d) %s\n", t.getId(), t.getNom()));
        System.out.println();

        System.out.println("Projets gérés par le chef (" + chef.getId() + "):");
        employeService.getProjetsGeresParEmploye(chef.getId())
                .forEach(pr -> System.out.printf("- (%d) %s\n", pr.getId(), pr.getNom()));
    }

    private static void afficherProjetEtTachesRealisees(Long projetId, ProjetService projetService) {
        Projet p = projetService.findById(projetId);

        // Match the exact look: spaces and month with capital first letter
        System.out.printf(
                "Projet : %d      Nom : %s     Date début : %s%n",
                p.getId(), p.getNom(), fmtLongTitleCase(p.getDateDebut())
        );

        System.out.println("Liste des tâches:");
        System.out.println("Num Nom            Date Début Réelle   Date Fin Réelle");

        List<Tache> taches = projetService.getTachesRealiseesAvecDates(projetId);
        for (Tache t : taches) {
            // Align like the sample
            System.out.printf("%-3d %-14s %-19s %s%n",
                    t.getId(),
                    t.getNom(),
                    fmt(t.getDateDebutReelle()),
                    fmt(t.getDateFinReelle())
            );
        }
    }

    private static String fmtLongTitleCase(java.time.LocalDate d) {
        if (d == null) return "";
        java.util.Locale FR = java.util.Locale.FRENCH;
        String s = d.format(java.time.format.DateTimeFormatter.ofPattern("d MMMM uuuu", FR));
        // Make month initial uppercase (e.g., "janvier" -> "Janvier")
        String[] parts = s.split(" ");
        if (parts.length >= 2 && !parts[1].isEmpty()) {
            parts[1] = parts[1].substring(0, 1).toUpperCase(FR) + parts[1].substring(1);
            return String.join(" ", parts);
        }
        return s;
    }

    private static String fmt(LocalDate d) {
        if (d == null) return "";
        return d.format(DateTimeFormatter.ofPattern("dd/MM/uuuu", FR));
    }

    private static String fmtLong(LocalDate d) {
        if (d == null) return "";
        // Exemple: 14 janvier 2013 (peut être en minuscules selon Locale)
        return d.format(DateTimeFormatter.ofPattern("d MMMM uuuu", FR));
    }
}