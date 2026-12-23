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
            } else if (choix.equals("4")) {
                afficherMeilleureEtPire();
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
        System.out.println("4 - Meilleure et moins bonne note");
        System.out.println("0 - Quitter");
        System.out.print("Votre choix : ");
    }

    // Demande les informations d'une note et l'ajoute à la liste
    static void ajouterNote() {
        System.out.print("Matière : ");
        String matiere = clavier.nextLine();
        double valeur = lireNombre("Note sur 20 : ", 0, 20);
        double coefficient = lireNombre("Coefficient (de 0.5 à 20) : ", 0.5, 20);
        notes.add(new Note(matiere, valeur, coefficient));
        System.out.println("Note ajoutée.");
    }

    // Redemande un nombre tant que la saisie n'est pas correcte
    static double lireNombre(String question, double min, double max) {
        while (true) {
            System.out.print(question);
            // On accepte la virgule : 12,5 devient 12.5
            String saisie = clavier.nextLine().replace(",", ".");
            try {
                double nombre = Double.parseDouble(saisie);
                if (nombre >= min && nombre <= max) {
                    return nombre;
                }
                System.out.println("Le nombre doit être entre " + min + " et " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Ce n'est pas un nombre.");
            }
        }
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

    static void afficherMeilleureEtPire() {
        if (notes.isEmpty()) {
            System.out.println("Aucune note enregistrée.");
            return;
        }
        // On part de la première note, puis on compare avec toutes les autres
        Note meilleure = notes.get(0);
        Note pire = notes.get(0);
        for (Note note : notes) {
            if (note.getValeur() > meilleure.getValeur()) {
                meilleure = note;
            }
            if (note.getValeur() < pire.getValeur()) {
                pire = note;
            }
        }
        System.out.println("Meilleure note : " + meilleure);
        System.out.println("Moins bonne note : " + pire);
    }
}
