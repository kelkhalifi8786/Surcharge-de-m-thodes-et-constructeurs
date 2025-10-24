package facture;

import java.util.ArrayList;

class Article {
    private String nom;
    private double prixUnitaire;
    private int quantite;
    private double tva;

    public Article(String nom, double prixUnitaire, int quantite, double tva) {
        this.nom = nom;
        this.prixUnitaire = prixUnitaire;
        this.quantite = quantite;
        this.tva = tva;
    }

    public double calculerTotal() {
        return prixUnitaire * quantite * (1 + tva / 100);
    }

    public void afficher() {
        System.out.println("Article : " + nom +
                " | Prix unitaire : " + prixUnitaire +
                " | Quantité : " + quantite +
                " | TVA : " + tva + "%");
    }
}

public class Facture {
    private ArrayList<Article> articles = new ArrayList<>();

    
    public void ajouterArticle(String nom, double prixUnitaire) {
        articles.add(new Article(nom, prixUnitaire, 1, 0));
    }

   
    public void ajouterArticle(String nom, double prixUnitaire, int quantite) {
        articles.add(new Article(nom, prixUnitaire, quantite, 0));
    }

   
    public void ajouterArticle(String nom, double prixUnitaire, int quantite, double tva) {
        articles.add(new Article(nom, prixUnitaire, quantite, tva));
    }

    public void afficherTotal() {
        double total = 0;
        System.out.println("\n📜 Détails de la facture :");
        for (Article a : articles) {
            a.afficher();
            total += a.calculerTotal();
        }
        System.out.println("\n💰 Total à payer : " + total + " DH");
    }

    public static void main(String[] args) {
        Facture facture = new Facture();
        facture.ajouterArticle("Stylo", 5.0);
        facture.ajouterArticle("Cahier", 10.0, 3);
        facture.ajouterArticle("Clé USB", 100.0, 2, 20.0);

        facture.afficherTotal();
    }
}
