package gestionnairenotes;

// Une note : une matière, une valeur sur 20 et un coefficient
public class Note {

    private String matiere;
    private double valeur;
    private double coefficient;

    public Note(String matiere, double valeur, double coefficient) {
        this.matiere = matiere;
        this.valeur = valeur;
        this.coefficient = coefficient;
    }

    public String getMatiere() {
        return matiere;
    }

    public double getValeur() {
        return valeur;
    }

    public double getCoefficient() {
        return coefficient;
    }

    // Texte utilisé quand on affiche la note
    @Override
    public String toString() {
        return matiere + " : " + valeur + "/20 (coefficient " + coefficient + ")";
    }
}
