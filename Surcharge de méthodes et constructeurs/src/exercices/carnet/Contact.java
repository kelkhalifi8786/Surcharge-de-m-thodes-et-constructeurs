package exercices.carnet;

public class Contact {
    private String nom;
    private String numeroTelephone;
    private String email;

    
    public Contact(String nom) {
        this.nom = nom;
        this.numeroTelephone = "Non défini";
        this.email = "Non défini";
    }


    public Contact(String nom, String numeroTelephone) {
        this.nom = nom;
        this.numeroTelephone = numeroTelephone;
        this.email = "Non défini";
    }

    
    public Contact(String nom, String numeroTelephone, String email) {
        this.nom = nom;
        this.numeroTelephone = numeroTelephone;
        this.email = email;
    }

    public void afficher() {
        System.out.println("Nom : " + nom);
        System.out.println("Téléphone : " + numeroTelephone);
        System.out.println("Email : " + email);
        System.out.println("-----------------------------");
    }
}
