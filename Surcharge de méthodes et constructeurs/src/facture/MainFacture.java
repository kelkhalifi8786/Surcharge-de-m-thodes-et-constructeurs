package facture;

public class MainFacture {
    public static void main(String[] args) {
        Facture facture = new Facture();

        
        facture.ajouterArticle("Stylo", 5.0);
        facture.ajouterArticle("Cahier", 10.0, 3);
        facture.ajouterArticle("Clé USB", 50.0, 2, 20.0);

        facture.afficherTotal();
    }
}
