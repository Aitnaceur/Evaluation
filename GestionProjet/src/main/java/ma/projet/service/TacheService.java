package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import ma.projet.classes.*;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.util.List;

public class TacheService implements IDao<Tache> {
    @Override
    public Tache save(Tache t) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            s.persist(t);
            tx.commit();
            return t;
        }
    }

    @Override
    public Tache update(Tache t) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            s.merge(t);
            tx.commit();
            return t;
        }
    }

    @Override
    public boolean delete(Long id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            Tache t = s.get(Tache.class, id);
            if (t != null) s.remove(t);
            tx.commit();
            return t != null;
        }
    }

    @Override
    public Tache findById(Long id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.get(Tache.class, id);
        }
    }

    @Override
    public List<Tache> findAll() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("from Tache", Tache.class).list();
        }
    }

    // --- Spécifiques ---
    public List<Tache> getTachesPrixSup(double seuil) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createNamedQuery("Tache.prixSup", Tache.class)
                    .setParameter("minPrix", seuil)
                    .list();
        }
    }

    public List<Tache> getTachesRealiseesEntre(LocalDate d1, LocalDate d2) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createNamedQuery("Tache.realiseesEntre", Tache.class)
                    .setParameter("d1", d1)
                    .setParameter("d2", d2)
                    .list();
        }
    }
}