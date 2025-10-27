package ma.projet.dao;

import ma.projet.beans.*;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class HommeService implements IDao<Homme> {
    @Override
    public Homme create(Homme h) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(h);
        tx.commit(); s.close();
        return h;
    }

    @Override
    public Homme update(Homme h) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.merge(h);
        tx.commit(); s.close();
        return h;
    }

    @Override
    public boolean delete(Long id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        Homme h = s.get(Homme.class, id);
        if (h != null) s.remove(h);
        tx.commit(); s.close();
        return h != null;
    }

    @Override
    public Homme findById(Long id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Homme h = s.get(Homme.class, id);
        s.close();
        return h;
    }

    @Override
    public List<Homme> findAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Homme> list = s.createQuery("FROM Homme", Homme.class).list();
        s.close();
        return list;
    }

    // (A) Épouses d’un homme entre deux dates (chevauchement période)
    public List<Femme> epousesEntre(Long hommeId, LocalDate d1, LocalDate d2) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        String jpql = "SELECT DISTINCT m.femme FROM Mariage m " +
                "WHERE m.homme.id = :hid AND m.dateDebut <= :d2 " +
                "AND (m.dateFin IS NULL OR m.dateFin >= :d1)";
        List<Femme> res = s.createQuery(jpql, Femme.class)
                .setParameter("hid", hommeId)
                .setParameter("d1", d1)
                .setParameter("d2", d2)
                .list();
        s.close();
        return res;
    }

    // (B) Détails des mariages d’un homme (affichage formaté)
    public void afficherDetailsMariages(Long hommeId) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Homme h = s.get(Homme.class, hommeId);
        if (h == null) { s.close(); System.out.println("Homme introuvable"); return; }
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/uuuu");

        String jpql = "FROM Mariage m WHERE m.homme.id = :hid ORDER BY m.dateDebut";
        List<Mariage> ms = s.createQuery(jpql, Mariage.class)
                .setParameter("hid", hommeId)
                .list();
        s.close();

        System.out.println("Nom : " + h.getNomComplet());
        System.out.println("Mariages En Cours :");
        int i = 1;
        for (Mariage m : ms) {
            if (m.estEnCours()) {
                System.out.printf(Locale.FRANCE,
                        "%d. Femme : %s   Date Début : %s    Nbr Enfants : %d%n",
                        i++, m.getFemme().getNomComplet(), f.format(m.getDateDebut()), m.getNbrEnfant());
            }
        }
        System.out.println();
        System.out.println("Mariages échoués :");
        i = 1;
        for (Mariage m : ms) {
            if (!m.estEnCours()) {
                System.out.printf(Locale.FRANCE,
                        "%d. Femme : %s   Date Début : %s    %nDate Fin : %s    Nbr Enfants : %d%n",
                        i++, m.getFemme().getNomComplet(), f.format(m.getDateDebut()),
                        f.format(m.getDateFin()), m.getNbrEnfant());
            }
        }
    }
}