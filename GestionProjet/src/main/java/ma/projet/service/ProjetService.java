package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import ma.projet.classes.*;
import org.hibernate.Session;
import org.hibernate.Transaction;


import java.util.List;


public class ProjetService implements IDao<Projet> {
    @Override
    public Projet save(Projet p) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            s.persist(p);
            tx.commit();
            return p;
        }
    }

    @Override
    public Projet update(Projet p) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            s.merge(p);
            tx.commit();
            return p;
        }
    }


    @Override
    public boolean delete(Long id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            Projet p = s.get(Projet.class, id);
            if (p != null) s.remove(p);
            tx.commit();
            return p != null;
        }
    }


    @Override
    public Projet findById(Long id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.get(Projet.class, id);
        }
    }


    @Override
    public List<Projet> findAll() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("from Projet", Projet.class).list();
        }
    }


    // --- Spécifiques ---
    public List<Tache> getTachesPlanifieesPourProjet(Long projetId) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "from Tache t where t.projet.id = :pid and t.dateDebutPlanifiee is not null";
            return s.createQuery(hql, Tache.class)
                    .setParameter("pid", projetId)
                    .list();
        }
    }


    public List<Tache> getTachesRealiseesAvecDates(Long projetId) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "from Tache t where t.projet.id = :pid and t.dateDebutReelle is not null and t.dateFinReelle is not null order by t.id";
            return s.createQuery(hql, Tache.class)
                    .setParameter("pid", projetId)
                    .list();
        }
    }
}