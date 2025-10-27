package ma.projet.dao;

import ma.projet.beans.*;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import jakarta.persistence.criteria.*;
import java.time.LocalDate;
import java.util.*;

public class FemmeService implements IDao<Femme> {
    @Override
    public Femme create(Femme f) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(f);
        tx.commit(); s.close();
        return f;
    }

    @Override
    public Femme update(Femme f) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.merge(f);
        tx.commit(); s.close();
        return f;
    }

    @Override
    public boolean delete(Long id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        Femme f = s.get(Femme.class, id);
        if (f != null) s.remove(f);
        tx.commit(); s.close();
        return f != null;
    }

    @Override
    public Femme findById(Long id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Femme f = s.get(Femme.class, id);
        s.close();
        return f;
    }

    @Override
    public List<Femme> findAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Femme> list = s.createQuery("FROM Femme", Femme.class).list();
        s.close();
        return list;
    }

    // (1) Requête native nommée: nombre d’enfants d’une femme entre deux dates
    public int nombreEnfantsEntre(Long femmeId, LocalDate d1, LocalDate d2) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        var q = s.createNamedQuery("Femme.childrenCountBetweenDates");
        q.setParameter("femmeId", femmeId);
        q.setParameter("d1", d1);
        q.setParameter("d2", d2);
        Number n = (Number) q.getSingleResult();
        s.close();
        return n == null ? 0 : n.intValue();
    }

    // (2) Requête nommée: femmes mariées au moins deux fois
    public List<Femme> femmesMariedAtLeastTwice() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Femme> list = s.createNamedQuery("Femme.marriedAtLeastTwice", Femme.class).list();
        s.close();
        return list;
    }

    // (3) Criteria API: nb d’hommes mariés à 4 femmes (chevauchement période)
    public int nbHommesMariesAQuatreFemmesEntre(LocalDate d1, LocalDate d2) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        CriteriaBuilder cb = s.getCriteriaBuilder();

        // SELECT h.id FROM Mariage m JOIN m.homme h WHERE overlap(d1,d2) GROUP BY h.id HAVING COUNT(DISTINCT m.femme) >= 4
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Mariage> m = cq.from(Mariage.class);
        Join<Mariage, Homme> h = m.join("homme");

        cq.select(h.get("id"));
        cq.where(
                cb.and(
                        cb.lessThanOrEqualTo(m.get("dateDebut"), d2),
                        cb.or(cb.isNull(m.get("dateFin")), cb.greaterThanOrEqualTo(m.get("dateFin"), d1))
                )
        );
        cq.groupBy(h.get("id"));
        cq.having(cb.greaterThanOrEqualTo(cb.countDistinct(m.get("femme")), 4L));

        var ids = s.createQuery(cq).getResultList();
        s.close();
        return ids.size();
    }

    // (4) La femme la plus âgée
    public Optional<Femme> femmeLaPlusAgee() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Femme f = s.createQuery("FROM Femme f ORDER BY f.dateNaissance ASC", Femme.class)
                .setMaxResults(1).uniqueResult();
        s.close();
        return Optional.ofNullable(f);
    }
}