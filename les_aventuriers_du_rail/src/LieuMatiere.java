package fr.utbm.ap4b.model;

/**
 * Représente une matière à valider sur le plateau (équivalent d'un Lieu/Ville).
 */
public class LieuMatiere {
    private final String nom;

    public LieuMatiere(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    @Override
    public String toString() {
        return nom;
    }
}
