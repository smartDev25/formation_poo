package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

    }

    static class PoupeeRusse{
        boolean ouvert;
        boolean estDansUnePoupee;
        boolean ferme;
        boolean pOuvert;
        boolean pContientPoupe;
        double pTaille;
        double taillePoupee;
        boolean poupecouranteEstDansP;
        boolean sorti;

        PoupeeRusse(boolean ouvert,  boolean estDansUnePoupee, boolean ferme,boolean pOuvert,boolean pContientPoupe
        ,double pTaille ,double taillePoupee,boolean poupecouranteEstDansP,boolean sorti){
            this.ouvert = ouvert;
            this.estDansUnePoupee = estDansUnePoupee;
            this.ferme = ferme;
            this.estDansUnePoupee = estDansUnePoupee;
            this.ouvert = ouvert;
            this.poupecouranteEstDansP = poupecouranteEstDansP;
            this.pOuvert = pOuvert;
            this.sorti = sorti;
        }

        //Methode ouvrir
        void Ouvrir(boolean ouvert,
                boolean estDansUnePoupee){
            
            if (ouvert == false && estDansUnePoupee == false)
            {
                ouvert = true;

            } else {
                ouvert = false;

            }
        }


        // Methode fermer
        void Fermer(boolean ferme, boolean estDansUnePoupee){
            

            if (ferme == false && estDansUnePoupee == false)
            {
                ferme = true;

            } else {
                ferme = false;

            }
        }


        //Methode Placerdans
        void Placerdans(boolean ouvert, boolean poupecouranteEstDansP){
           
            if (ouvert == false && estDansUnePoupee == false && pOuvert == true && pContientPoupe == false && pTaille > taillePoupee){

                poupecouranteEstDansP = true;
            } else {
                poupecouranteEstDansP = false;
            }

        }


        //Methode Placerdans
        void SortirDe(boolean sorti, boolean poupecouranteEstDansP, boolean pOuvert){

            if (poupecouranteEstDansP == true && pOuvert == true){
                sorti = true;
            } else {
                sorti = false;
            }
        }
    }
}