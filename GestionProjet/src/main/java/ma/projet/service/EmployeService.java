package ma.projet.service;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import ma.projet.classes.*;
import org.hibernate.Session;
import org.hibernate.Transaction;


import java.util.List;


public class EmployeService implements IDao<Employe> {
    @Override
    public Employe save(Employe e) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            s.persist(e);
            tx.commit();
            return e;
        }
    }


    @Override
public Employe update(Employe e) {
    try (Session s = HibernateUtil.getSessionFactory().openSession()) {
        Transaction tx = s.beginTransaction();
        s.merge(e);
        tx.commit();
        return e;
    }
}


@Override
public boolean delete(Long id) {
    try (Session s = HibernateUtil.getSessionFactory().openSession()) {
        Transaction tx = s.beginTransaction();
        Employe e = s.get(Employe.class, id);
        if (e != null) s.remove(e);
        tx.commit();
        return e != null;
    }
}


@Override
public Employe findById(Long id) {
    try (Session s = HibernateUtil.getSessionFactory().openSession()) {
        return s.get(Employe.class, id);
    }
}


@Override
public List<Employe> findAll() {
    try (Session s = HibernateUtil.getSessionFactory().openSession()) {
        return s.createQuery("from Employe", Employe.class).list();
    }
}


// --- Spécifiques ---
public List<Tache> getTachesRealiseesParEmploye(Long employeId) {
    try (Session s = HibernateUtil.getSessionFactory().openSession()) {
        String hql = "select distinct et.tache from EmployeTache et " +
                "where et.employe.id = :eid and et.tache.dateDebutReelle is not null and et.tache.dateFinReelle is not null";
        return s.createQuery(hql, Tache.class)
                .setParameter("eid", employeId)
                .list();
    }
}


public List<Projet> getProjetsGeresParEmploye(Long employeId) {
    try (Session s = HibernateUtil.getSessionFactory().openSession()) {
        String hql = "from Projet p where p.manager.id = :eid";
        return s.createQuery(hql, Projet.class)
                .setParameter("eid", employeId)
                .list();
    }
}
}