package gestionnairenotes;

import java.util.Scanner;

// Programme principal : affiche un menu et exécute le choix de l'utilisateur
public class Main {

    static Scanner clavier = new Scanner(System.in);

    public static void main(String[] args) {
        String choix = "";
        while (!choix.equals("0")) {
            afficherMenu();
            choix = clavier.nextLine().trim();

            if (choix.equals("0")) {
                System.out.println("Au revoir !");
            } else {
                System.out.println("Choix inconnu, recommencez.");
            }
        }
    }

    static void afficherMenu() {
        System.out.println();
        System.out.println("=== GESTIONNAIRE DE NOTES ===");
        System.out.println("0 - Quitter");
        System.out.print("Votre choix : ");
    }
}
