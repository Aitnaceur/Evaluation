package com.example.service;

import com.example.dao.IDao;
import com.example.util.HibernateUtil;
import com.example.classes.*;
import org.hibernate.Session; import org.hibernate.Transaction;
import java.util.*;


public class LigneCommandeService implements IDao<LigneCommandeProduit, LigneCommandeProduitId> {
    @Override
    public boolean create(LigneCommandeProduit o){
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()){
            tx = s.beginTransaction();

            // Reattach parents to this Session
            Commande managedCmd = s.get(Commande.class, o.getCommande().getId());
            Produit  managedPrd = s.get(Produit.class,  o.getProduit().getId());
            o.setCommande(managedCmd);
            o.setProduit(managedPrd);

            s.persist(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null && tx.isActive()) tx.rollback();
            e.printStackTrace();                 // <- keep this so you see the real cause next time
            return false;
        }
    }

    @Override public boolean update(LigneCommandeProduit o){ Transaction tx=null; try(Session s=HibernateUtil.getSessionFactory().openSession()){
        tx=s.beginTransaction(); s.merge(o); tx.commit(); return true;
    }catch(Exception e){ if(tx!=null) tx.rollback(); return false; }}
    @Override public boolean delete(LigneCommandeProduit o){ Transaction tx=null; try(Session s=HibernateUtil.getSessionFactory().openSession()){
        tx=s.beginTransaction(); s.remove(s.merge(o)); tx.commit(); return true;
    }catch(Exception e){ if(tx!=null) tx.rollback(); return false; }}
    @Override public LigneCommandeProduit findById(LigneCommandeProduitId id){ try(Session s=HibernateUtil.getSessionFactory().openSession()){
        return s.get(LigneCommandeProduit.class,id);
    }}
    @Override public List<LigneCommandeProduit> findAll(){ try(Session s=HibernateUtil.getSessionFactory().openSession()){
        return s.createQuery("from LigneCommandeProduit", LigneCommandeProduit.class).getResultList();
    }}
}