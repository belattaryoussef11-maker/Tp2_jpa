package com.epsi.jpa.main;

import com.epsi.jpa.entity.Livre;
import javax.persistence.*;
import java.util.List;

public class BibliothequeMain {

    public static void main(String[] args) {


        EntityManagerFactory emf = Persistence.createEntityManagerFactory("BibliothequeUnit");
        EntityManager em = emf.createEntityManager();

        System.out.println("=== TP JPA 02 ===\n");


        System.out.println("1. FIND :");
        Livre livre1 = em.find(Livre.class, 1);
        System.out.println(livre1.getTitre() + " - " + livre1.getAuteur());


        System.out.println("\n2. INSERT :");
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        Livre nouveauLivre = new Livre("Le Petit Prince", "Antoine de Saint-Exupéry");
        em.persist(nouveauLivre);
        tx.commit();
        System.out.println("Livre ajouté : " + nouveauLivre.getTitre());


        System.out.println("\n3. UPDATE :");
        tx.begin();
        Livre livre5 = em.find(Livre.class, 5);
        livre5.setTitre("Du plaisir dans la cuisine");
        tx.commit();
        System.out.println("Titre modifié : " + livre5.getTitre());


        System.out.println("\n4. JPQL PAR TITRE :");
        TypedQuery<Livre> query1 = em.createQuery("SELECT l FROM Livre l WHERE l.titre = :titre", Livre.class);
        query1.setParameter("titre", "Germinal");
        Livre livre = query1.getSingleResult();
        System.out.println(livre.getTitre() + " - " + livre.getAuteur());


        System.out.println("\n5. JPQL PAR AUTEUR :");
        TypedQuery<Livre> query2 = em.createQuery("SELECT l FROM Livre l WHERE l.auteur = :auteur", Livre.class);
        query2.setParameter("auteur", "Jules Verne");
        List<Livre> livresAuteur = query2.getResultList();
        for (Livre l : livresAuteur) {
            System.out.println(l.getTitre());
        }

        System.out.println("\n6. DELETE :");
        tx.begin();
        Livre livre4 = em.find(Livre.class, 4);
        if (livre4 != null) {
            em.remove(livre4);
            tx.commit();
            System.out.println("Livre supprimé");
        } else {
            tx.rollback();
            System.out.println("Livre non trouvé");
        }

        System.out.println("\n7. TOUS LES LIVRES :");
        TypedQuery<Livre> query3 = em.createQuery("SELECT l FROM Livre l", Livre.class);
        List<Livre> tousLivres = query3.getResultList();
        for (Livre l : tousLivres) {
            System.out.println(l.getTitre() + " - " + l.getAuteur());
        }
        em.close();
        emf.close();
    }
}