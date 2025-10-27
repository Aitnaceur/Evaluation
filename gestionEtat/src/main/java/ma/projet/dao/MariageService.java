package ma.projet.dao;

import ma.projet.beans.Mariage;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class MariageService implements IDao<Mariage> {
    @Override
    public Mariage create(Mariage m) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(m);
        tx.commit(); s.close();
        return m;
    }

    @Override
    public Mariage update(Mariage m) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.merge(m);
        tx.commit(); s.close();
        return m;
    }

    @Override
    public boolean delete(Long id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        Mariage m = s.get(Mariage.class, id);
        if (m != null) s.remove(m);
        tx.commit(); s.close();
        return m != null;
    }

    @Override
    public Mariage findById(Long id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Mariage m = s.get(Mariage.class, id);
        s.close();
        return m;
    }

    @Override
    public List<Mariage> findAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Mariage> list = s.createQuery("FROM Mariage", Mariage.class).list();
        s.close();
        return list;
    }
}