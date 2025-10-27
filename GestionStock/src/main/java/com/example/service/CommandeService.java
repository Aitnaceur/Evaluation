package com.example.service;

import com.example.dao.IDao;
import com.example.util.HibernateUtil;
import com.example.classes.*;
import org.hibernate.Session; import org.hibernate.Transaction;
import java.time.format.DateTimeFormatter; import java.util.*; import java.util.Locale;


public class CommandeService implements IDao<Commande, Long> {
    @Override public boolean create(Commande o){ Transaction tx=null; try(Session s=HibernateUtil.getSessionFactory().openSession()){
        tx=s.beginTransaction(); s.persist(o); tx.commit(); return true;
    }catch(Exception e){ if(tx!=null) tx.rollback(); return false; }}
    @Override public boolean update(Commande o){ Transaction tx=null; try(Session s=HibernateUtil.getSessionFactory().openSession()){
        tx=s.beginTransaction(); s.merge(o); tx.commit(); return true;
    }catch(Exception e){ if(tx!=null) tx.rollback(); return false; }}
    @Override public boolean delete(Commande o){ Transaction tx=null; try(Session s=HibernateUtil.getSessionFactory().openSession()){
        tx=s.beginTransaction(); s.remove(s.merge(o)); tx.commit(); return true;
    }catch(Exception e){ if(tx!=null) tx.rollback(); return false; }}
    @Override public Commande findById(Long id){ try(Session s=HibernateUtil.getSessionFactory().openSession()){
        return s.get(Commande.class,id);
    }}
    @Override public List<Commande> findAll(){ try(Session s=HibernateUtil.getSessionFactory().openSession()){
        return s.createQuery("from Commande", Commande.class).getResultList();
    }}


    // Impression formatée d'une commande (Exemple demandé)
    public String formatCommande(Long cmdId){
        try(Session s=HibernateUtil.getSessionFactory().openSession()){
            Commande cmd = s.get(Commande.class, cmdId);
            if(cmd==null) return "Commande introuvable";
            List<LigneCommandeProduit> lignes = s.createQuery(
                    "from LigneCommandeProduit l join fetch l.produit where l.commande.id = :id",
                    LigneCommandeProduit.class).setParameter("id", cmdId).getResultList();
            StringBuilder out = new StringBuilder();
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("d MMMM uuuu", Locale.FRENCH);
            out.append("Commande : ").append(cmd.getId()).append(" Date : ").append(cmd.getDate().format(fmt)).append('\n');
            out.append("Liste des produits :\n");
            out.append(String.format("%-12s%-10s%-10s\n", "Référence", "Prix", "Quantité"));
            for (LigneCommandeProduit l : lignes) {
                out.append(String.format("%-12s%-10.0f%-10d\n", l.getProduit().getReference(), l.getProduit().getPrix(), l.getQuantite()));
            }
            return out.toString();
        }
    }
}