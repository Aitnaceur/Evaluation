package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import ma.projet.classes.*;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class EmployeTacheService implements IDao<EmployeTache> {
    @Override
    public EmployeTache save(EmployeTache et) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            // Reattaches detached associations (Employe, Tache) and saves the link
            et = s.merge(et);
            tx.commit();
            return et;
        }
    }

    @Override
    public EmployeTache update(EmployeTache et) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            et = s.merge(et);
            tx.commit();
            return et;
        }
    }

    @Override
    public boolean delete(Long compositeUnused) {
        throw new UnsupportedOperationException("Use deleteById(EmployeTacheId) for composite key");
    }

    public boolean deleteById(EmployeTacheId id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            EmployeTache et = s.get(EmployeTache.class, id);
            if (et != null) s.remove(et);
            tx.commit();
            return et != null;
        }
    }

    @Override
    public EmployeTache findById(Long compositeUnused) {
        throw new UnsupportedOperationException("Use findById(EmployeTacheId)");
    }

    public EmployeTache findById(EmployeTacheId id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.get(EmployeTache.class, id);
        }
    }

    @Override
    public List<EmployeTache> findAll() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("from EmployeTache", EmployeTache.class).list();
        }
    }

    public EmployeTache affecter(Employe e, Tache t, double heures) {
        // e and t are already persisted (but detached); merge will reattach them
        return save(new EmployeTache(e, t, heures));
    }
}
