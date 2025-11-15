//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Marque apple = new Marque("apple");
        Telephone iphone = new Telephone(34000, "iphone", apple);
        System.out.println(iphone.nom);
    }
}
class Telephone {
    int pixels;
    String nom;
    Marque marque;

    public Telephone(int pixels, String nom, Marque marque){
        this.pixels = pixels;
        this.nom = nom;
        this.marque = marque;
    }
}

class Marque {
    String nom;
    public Marque(String nom){
        this.nom = nom;
    }
}
   /* Class Livre {
        String titre;
        String auteur;
        int nombreDePage;
        String editeur="OC";
    }*/