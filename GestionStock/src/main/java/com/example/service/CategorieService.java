package com.example.service;

import com.example.dao.IDao;
import com.example.util.HibernateUtil;
import com.example.classes.Categorie;
import org.hibernate.Session; import org.hibernate.Transaction;
import java.util.*;


public class CategorieService implements IDao<Categorie, Long> {
    @Override public boolean create(Categorie o) {
        Transaction tx=null; try (Session s = HibernateUtil.getSessionFactory().openSession()){
            tx=s.beginTransaction(); s.persist(o); tx.commit(); return true;
        } catch(Exception e){ if(tx!=null) tx.rollback(); e.printStackTrace(); return false; }
    }
    @Override public boolean update(Categorie o){ Transaction tx=null; try(Session s=HibernateUtil.getSessionFactory().openSession()){
        tx=s.beginTransaction(); s.merge(o); tx.commit(); return true;
    }catch(Exception e){ if(tx!=null) tx.rollback(); return false; }}
    @Override public boolean delete(Categorie o){ Transaction tx=null; try(Session s=HibernateUtil.getSessionFactory().openSession()){
        tx=s.beginTransaction(); s.remove(s.merge(o)); tx.commit(); return true;
    }catch(Exception e){ if(tx!=null) tx.rollback(); return false; }}
    @Override public Categorie findById(Long id){ try(Session s=HibernateUtil.getSessionFactory().openSession()){
        return s.get(Categorie.class,id);
    }}
    @Override public List<Categorie> findAll(){ try(Session s=HibernateUtil.getSessionFactory().openSession()){
        return s.createQuery("from Categorie", Categorie.class).getResultList();
    }}
}