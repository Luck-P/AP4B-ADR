package fr.utbm.ap4b.model;

import java.util.Objects;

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
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LieuMatiere that)) return false;
        return Objects.equals(nom, that.nom);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nom);
    }

    @Override
    public String toString() {
        return nom;
    }
}
