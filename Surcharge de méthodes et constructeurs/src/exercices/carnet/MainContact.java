package exercices.carnet;

public class MainContact {
    public static void main(String[] args) {
        Contact c1 = new Contact("Ali");
        Contact c2 = new Contact("Sara", "0612345678");
        Contact c3 = new Contact("Hicham", "0699887766", "hicham@mail.com");

        c1.afficher();
        c2.afficher();
        c3.afficher();
    }
}
