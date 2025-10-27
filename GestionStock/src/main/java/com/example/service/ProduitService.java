package com.example.service;

import com.example.classes.LigneCommandeProduit;
import com.example.classes.Produit;
import com.example.dao.IDao;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.time.LocalDate;
import java.util.*;


public class ProduitService implements IDao<Produit, Long> {
    @Override public boolean create(Produit o){ Transaction tx=null; try(Session s= HibernateUtil.getSessionFactory().openSession()){
        tx=s.beginTransaction(); s.persist(o); tx.commit(); return true;
    }catch(Exception e){ if(tx!=null) tx.rollback(); e.printStackTrace(); return false; }}
    @Override public boolean update(Produit o){ Transaction tx=null; try(Session s=HibernateUtil.getSessionFactory().openSession()){
        tx=s.beginTransaction(); s.merge(o); tx.commit(); return true;
    }catch(Exception e){ if(tx!=null) tx.rollback(); return false; }}
    @Override public boolean delete(Produit o){ Transaction tx=null; try(Session s=HibernateUtil.getSessionFactory().openSession()){
        tx=s.beginTransaction(); s.remove(s.merge(o)); tx.commit(); return true;
    }catch(Exception e){ if(tx!=null) tx.rollback(); return false; }}
    @Override public Produit findById(Long id){ try(Session s=HibernateUtil.getSessionFactory().openSession()){
        return s.get(Produit.class,id);
    }}
    @Override public List<Produit> findAll(){ try(Session s=HibernateUtil.getSessionFactory().openSession()){
        return s.createQuery("from Produit", Produit.class).getResultList();
    }}


    // 1) Liste des produits par catégorie
    public List<Produit> findByCategorie(Long categorieId){
        try(Session s=HibernateUtil.getSessionFactory().openSession()){
            return s.createQuery("select p from Produit p where p.categorie.id = :cid", Produit.class)
                    .setParameter("cid", categorieId)
                    .getResultList();
        }
    }


    // 2) Produits commandés entre deux dates (on retourne les lignes pour avoir les quantités)
    public List<LigneCommandeProduit> findProduitsCommandesEntre(LocalDate d1, LocalDate d2){
        try(Session s=HibernateUtil.getSessionFactory().openSession()){
            return s.createQuery("from LigneCommandeProduit l where l.commande.date between :d1 and :d2", LigneCommandeProduit.class)
                    .setParameter("d1", d1)
                    .setParameter("d2", d2)
                    .getResultList();
        }
    }


    // 3) Produits commandés dans une commande donnée
    public List<LigneCommandeProduit> findProduitsParCommande(Long cmdId){
        try(Session s=HibernateUtil.getSessionFactory().openSession()){
            return s.createQuery("from LigneCommandeProduit l join fetch l.produit where l.commande.id = :id", LigneCommandeProduit.class)
                    .setParameter("id", cmdId)
                    .getResultList();
        }
    }


    // 4) Produits avec prix > 100 DH via requête nommée
    public List<Produit> findPrixSuperieur(double min){
        try(Session s=HibernateUtil.getSessionFactory().openSession()){
            return s.createNamedQuery("Produit.prixSup", Produit.class)
                    .setParameter("minPrix", min)
                    .getResultList();
        }
    }
}