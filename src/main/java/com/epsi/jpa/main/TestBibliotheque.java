package com.epsi.jpa.main;

import com.epsi.jpa.entity.Client;
import com.epsi.jpa.entity.Emprunt;
import com.epsi.jpa.entity.Livre;
import javax.persistence.*;
import java.util.List;

public class TestBibliotheque {

    public static void main(String[] args) {

        //connexion JPA
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("BibliothequeUnit");
        EntityManager em = emf.createEntityManager();

        System.out.println("=== TP JPA 03 - Relations ===\n");

        // livres
        System.out.println("1. EMPRUNT ET SES LIVRES :");
        TypedQuery<Emprunt> query1 = em.createQuery(
                "SELECT e FROM Emprunt e WHERE e.id = :id", Emprunt.class);
        query1.setParameter("id", 2);
        Emprunt emprunt = query1.getSingleResult();

        System.out.println("Emprunt ID: " + emprunt.getId());
        System.out.println("Client: " + emprunt.getClient().getPrenom() + " " + emprunt.getClient().getNom());
        System.out.println("Date debut: " + emprunt.getDateDebut());
        System.out.println("Livres empruntes:");
        for (Livre livre : emprunt.getLivres()) {
            System.out.println("  - " + livre.getTitre());
        }

        // les emprunts d'un client
        System.out.println("\n2. EMPRUNTS D'UN CLIENT :");
        TypedQuery<Emprunt> query2 = em.createQuery(
                "SELECT e FROM Emprunt e WHERE e.client.id = :clientId", Emprunt.class);
        query2.setParameter("clientId", 3);
        List<Emprunt> emprunts = query2.getResultList();

        System.out.println("Emprunts du client Pierre Brigand:");
        for (Emprunt e : emprunts) {
            System.out.println("  Emprunt ID: " + e.getId() + " - Date: " + e.getDateDebut());
            for (Livre l : e.getLivres()) {
                System.out.println("    - " + l.getTitre());
            }
        }

    }
}
