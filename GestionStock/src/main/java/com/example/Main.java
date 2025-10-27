package com.example;

import com.example.classes.*;
import com.example.service.*;
import java.time.LocalDate;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        CategorieService catSrv = new CategorieService();
        ProduitService prodSrv = new ProduitService();
        CommandeService cmdSrv = new CommandeService();
        LigneCommandeService lcpSrv = new LigneCommandeService();


// --- Données de base ---
        Categorie laptops = new Categorie("LAP", "Laptops");
        Categorie periphs = new Categorie("PER", "Périphériques");
        catSrv.create(laptops); catSrv.create(periphs);


        Produit p1 = new Produit("ES12",120, laptops);
        Produit p2 = new Produit("ZR85",100, periphs);
        Produit p3 = new Produit("EE85",200, laptops);
        prodSrv.create(p1); prodSrv.create(p2); prodSrv.create(p3);


        Commande c1 = new Commande(LocalDate.of(2013,3,14));
        Commande c2 = new Commande(LocalDate.of(2013,4,10));
        cmdSrv.create(c1); cmdSrv.create(c2);


// Lignes de commande (quantité)
        lcpSrv.create(makeLigne(c1, p1, 7));
        lcpSrv.create(makeLigne(c1, p2, 14));
        lcpSrv.create(makeLigne(c1, p3, 5));
        lcpSrv.create(makeLigne(c2, p3, 2));


// 1) Produits par catégorie
        System.out.println("\nProduits (catégorie Laptops):");
        prodSrv.findByCategorie(laptops.getId()).forEach(pr ->
                System.out.println(pr.getReference()+" "+pr.getPrix()+" DH"));


// 2) Produits commandés entre deux dates
        System.out.println("\nProduits commandés entre 01/03/2013 et 31/03/2013:");
        prodSrv.findProduitsCommandesEntre(LocalDate.of(2013,3,1), LocalDate.of(2013,3,31))
                .forEach(l -> System.out.println(l.getProduit().getReference()+" x"+l.getQuantite()));


// 3) Produits d'une commande donnée (avec formatage demandé)
        System.out.println("\n"+cmdSrv.formatCommande(c1.getId()));


// 4) Requête nommée: prix > 100 DH
        System.out.println("Produits avec prix > 100 DH:");
        List<Produit> chers = prodSrv.findPrixSuperieur(100);
        chers.forEach(pr -> System.out.println(pr.getReference()+" "+pr.getPrix()+" DH"));
    }


    private static LigneCommandeProduit makeLigne(Commande c, Produit p, int q){
        LigneCommandeProduit l = new LigneCommandeProduit();
        l.setCommande(c); l.setProduit(p); l.setQuantite(q);
        return l;
    }
}