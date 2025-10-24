package CompteBancaire;

public class CompteBancaire {
    private String numeroCompte;
    private double solde;
    private String codeSecurite;

 
    public CompteBancaire(String numeroCompte, String codeSecurite) {
        this.numeroCompte = numeroCompte;
        this.codeSecurite = codeSecurite;
        this.solde = 0.0;
    }

    // Constructeur avec solde initial
    public CompteBancaire(String numeroCompte, double soldeInitial, String codeSecurite) {
        this.numeroCompte = numeroCompte;
        this.codeSecurite = codeSecurite;
        this.solde = soldeInitial;
    }

    public void afficherSolde() {
        System.out.println("Solde du compte " + numeroCompte + " : " + solde + " DH");
    }

    public void retrait(double montant) {
        if (montant > 0 && montant <= solde) {
            solde -= montant;
            System.out.println("Retrait de " + montant + " DH effectué.");
        } else {
            System.out.println("Opération impossible : montant invalide ou solde insuffisant.");
        }
    }

    public void retrait(double montant, String codeEntre) {
        if (codeEntre.equals(codeSecurite)) {
            retrait(montant);
        } else {
            System.out.println("Code de sécurité incorrect.");
        }
    }

    public void depot(double montant) {
        if (montant > 0) {
            solde += montant;
            System.out.println("Dépôt de " + montant + " DH effectué.");
        } else {
            System.out.println("Montant de dépôt invalide.");
        }
    }

    public static void main(String[] args) {
        CompteBancaire compte1 = new CompteBancaire("A123", "abcd123");
        compte1.depot(500);
        compte1.retrait(200);
        compte1.afficherSolde();

        System.out.println("---------------------------");

        CompteBancaire compte2 = new CompteBancaire("B456", 1000, "xyz789");
        compte2.retrait(300, "xyz789");
        compte2.retrait(100, "0000");
        compte2.afficherSolde();
    }
}
