package ma.projet;

import ma.projet.beans.*;
import ma.projet.dao.*;

import java.time.LocalDate;
import java.util.List;

public class TestApp {
    public static void main(String[] args) {
        HommeService hommeSrv = new HommeService();
        FemmeService femmeSrv = new FemmeService();
        MariageService mariageSrv = new MariageService();

        // --- Créer 5 hommes ---
        Homme h1 = mkHomme("SAFI", "SAID", LocalDate.of(1960, 5, 12));
        Homme h2 = mkHomme("EL FASSI", "OMAR", LocalDate.of(1970, 3, 20));
        Homme h3 = mkHomme("BENNANI", "NABIL", LocalDate.of(1975, 7, 9));
        Homme h4 = mkHomme("AMRANI", "YASSINE", LocalDate.of(1980, 1, 2));
        Homme h5 = mkHomme("KHALIL", "RACHID", LocalDate.of(1965, 11, 30));
        for (Homme h : List.of(h1,h2,h3,h4,h5)) hommeSrv.create(h);

        // --- Créer 10 femmes ---
        Femme f1 = mkFemme("RAMI", "SALIMA", LocalDate.of(1965, 1, 5));
        Femme f2 = mkFemme("ALI", "AMAL", LocalDate.of(1968, 4, 17));
        Femme f3 = mkFemme("ALAOUI", "WAFA", LocalDate.of(1972, 6, 1));
        Femme f4 = mkFemme("ALAMI", "KARIMA", LocalDate.of(1963, 9, 9)); // la plus âgée probable
        Femme f5 = mkFemme("SABIR", "HANA", LocalDate.of(1978, 12, 25));
        Femme f6 = mkFemme("NACIRI", "NOUR", LocalDate.of(1982, 2, 14));
        Femme f7 = mkFemme("EL IDRISSI", "IMANE", LocalDate.of(1985, 8, 22));
        Femme f8 = mkFemme("BOUAZZA", "SARA", LocalDate.of(1990, 10, 10));
        Femme f9 = mkFemme("HADDAD", "LAMIA", LocalDate.of(1979, 3, 3));
        Femme f10 = mkFemme("JABRI", "ASMAA", LocalDate.of(1988, 5, 18));
        for (Femme f : List.of(f1,f2,f3,f4,f5,f6,f7,f8,f9,f10)) femmeSrv.create(f);

        // --- Mariages ---
        // h1 (SAFI SAID) : 3 en cours + 1 échoué -> correspond à l'exemple
        mkMariage(mariageSrv, h1, f4, LocalDate.of(1989,9,3), LocalDate.of(1990,9,3), 0);
        mkMariage(mariageSrv, h1, f1, LocalDate.of(1990,9,3), null, 4);
        mkMariage(mariageSrv, h1, f2, LocalDate.of(1995,9,3), null, 2);
        mkMariage(mariageSrv, h1, f3, LocalDate.of(2000,11,4), null, 3);

        // h2 : 2 mariages
        mkMariage(mariageSrv, h2, f5, LocalDate.of(2001,1,1), LocalDate.of(2005,1,1), 1);
        mkMariage(mariageSrv, h2, f6, LocalDate.of(2006,2,2), null, 2);

        // h3 : 4 femmes (pour le critère >=4)
        mkMariage(mariageSrv, h3, f7, LocalDate.of(2010,1,1), null, 1);
        mkMariage(mariageSrv, h3, f8, LocalDate.of(2011,1,1), null, 0);
        mkMariage(mariageSrv, h3, f9, LocalDate.of(2012,1,1), null, 2);
        mkMariage(mariageSrv, h3, f10, LocalDate.of(2013,1,1), null, 3);

        // h4/h5 : quelques données
        mkMariage(mariageSrv, h4, f5, LocalDate.of(2014,5,5), null, 1);

        // ==== Affichages demandés ====
        System.out.println(" 1) Liste des femmes :");
        femmeSrv.findAll().forEach(f -> System.out.println("- " + f.getNomComplet()));

        System.out.println(" 2) Femme la plus âgée :");
        femmeSrv.femmeLaPlusAgee().ifPresent(f ->
                System.out.println(f.getNomComplet() + " (naissance: " + f.getDateNaissance() + ")"));

        System.out.println(" 3) Épouses de SAFI SAID entre 1990 et 2001 :");
        hommeSrv.epousesEntre(h1.getId(), LocalDate.of(1990,1,1), LocalDate.of(2001,12,31))
                .forEach(f -> System.out.println("- " + f.getNomComplet()));

        System.out.println(" 4) Nombre d’enfants de SALIMA RAMI entre 1980 et 2020 :");
        int nb = femmeSrv.nombreEnfantsEntre(f1.getId(), LocalDate.of(1980,1,1), LocalDate.of(2020,12,31));
        System.out.println(nb);

        System.out.println("5) Femmes mariées deux fois ou plus :");
        femmeSrv.femmesMariedAtLeastTwice().forEach(f -> System.out.println("- " + f.getNomComplet()));

        System.out.println(" 6) Nombre d’hommes mariés à 4 femmes entre 2009 et 2015 :");
        int nbHommes = femmeSrv.nbHommesMariesAQuatreFemmesEntre(LocalDate.of(2009,1,1), LocalDate.of(2015,12,31));
        System.out.println(nbHommes);

        System.out.println(" 7) Détails des mariages de SAFI SAID : ");
        hommeSrv.afficherDetailsMariages(h1.getId());
    }

    private static Homme mkHomme(String nom, String prenom, LocalDate dn) {
        Homme h = new Homme();
        h.setNom(nom); h.setPrenom(prenom); h.setAdresse("Rabat"); h.setTelephone("0600000000");
        h.setDateNaissance(dn);
        return h;
    }

    private static Femme mkFemme(String nom, String prenom, LocalDate dn) {
        Femme f = new Femme();
        f.setNom(nom); f.setPrenom(prenom); f.setAdresse("Casablanca"); f.setTelephone("0700000000");
        f.setDateNaissance(dn);
        return f;
    }

    private static void mkMariage(MariageService srv, Homme h, Femme f, LocalDate dd, LocalDate df, int enfants) {
        Mariage m = new Mariage();
        m.setHomme(h); m.setFemme(f); m.setDateDebut(dd); m.setDateFin(df); m.setNbrEnfant(enfants);
        srv.create(m);
    }
}