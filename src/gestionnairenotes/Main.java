package gestionnairenotes;

import java.util.ArrayList;
import java.util.Scanner;

// Programme principal : affiche un menu et exécute le choix de l'utilisateur
public class Main {

    static Scanner clavier = new Scanner(System.in);
    static ArrayList<Note> notes = new ArrayList<Note>();

    public static void main(String[] args) {
        String choix = "";
        while (!choix.equals("0")) {
            afficherMenu();
            choix = clavier.nextLine().trim();

            if (choix.equals("0")) {
                System.out.println("Au revoir !");
            } else if (choix.equals("1")) {
                ajouterNote();
            } else if (choix.equals("2")) {
                afficherNotes();
            } else if (choix.equals("3")) {
                afficherMoyenne();
            } else {
                System.out.println("Choix inconnu, recommencez.");
            }
        }
    }

    static void afficherMenu() {
        System.out.println();
        System.out.println("=== GESTIONNAIRE DE NOTES ===");
        System.out.println("1 - Ajouter une note");
        System.out.println("2 - Afficher les notes");
        System.out.println("3 - Calculer la moyenne");
        System.out.println("0 - Quitter");
        System.out.print("Votre choix : ");
    }

    // Demande les informations d'une note et l'ajoute à la liste
    static void ajouterNote() {
        System.out.print("Matière : ");
        String matiere = clavier.nextLine();
        System.out.print("Note sur 20 : ");
        double valeur = Double.parseDouble(clavier.nextLine());
        System.out.print("Coefficient : ");
        double coefficient = Double.parseDouble(clavier.nextLine());
        notes.add(new Note(matiere, valeur, coefficient));
        System.out.println("Note ajoutée.");
    }

    static void afficherNotes() {
        if (notes.isEmpty()) {
            System.out.println("Aucune note enregistrée.");
            return;
        }
        for (Note note : notes) {
            System.out.println(note);
        }
    }

    // Moyenne = somme des (note x coefficient) / somme des coefficients
    static double calculerMoyenne() {
        double total = 0;
        double totalCoefficients = 0;
        for (Note note : notes) {
            total = total + note.getValeur() * note.getCoefficient();
            totalCoefficients = totalCoefficients + note.getCoefficient();
        }
        return total / totalCoefficients;
    }

    static void afficherMoyenne() {
        if (notes.isEmpty()) {
            System.out.println("Aucune note enregistrée.");
            return;
        }
        // %.2f affiche le nombre avec 2 chiffres après la virgule
        System.out.println(String.format("Moyenne : %.2f/20", calculerMoyenne()));
    }
}
