package fr.utbm.ap4b.model;

/**
 * Représente une session de révision reliant deux matières (équivalent d'une Route).
 */
public class RouteSession {
    private final LieuMatiere depart;
    private final LieuMatiere arrivee;
    private final int longueur;
    private final CouleurRessource couleurRessource;
    private final boolean estEnBinome; // Équivalent de route double
    private JoueurEtudiant proprietaire;

    public RouteSession(LieuMatiere depart, LieuMatiere arrivee, int longueur,
                        CouleurRessource couleurRessource, boolean estEnBinome) {
        this.depart = depart;
        this.arrivee = arrivee;
        this.longueur = longueur;
        this.couleurRessource = couleurRessource;
        this.estEnBinome = estEnBinome;
        this.proprietaire = null;
    }

    public LieuMatiere getDepart() { return depart; }
    public LieuMatiere getArrivee() { return arrivee; }
    public int getLongueur() { return longueur; }
    public CouleurRessource getCouleurRessource() { return couleurRessource; }
    public boolean isEstEnBinome() { return estEnBinome; }
    public JoueurEtudiant getProprietaire() { return proprietaire; }
    public void setProprietaire(JoueurEtudiant proprietaire) { this.proprietaire = proprietaire; }

    public boolean estDisponible() {
        return this.proprietaire == null;
    }

    public boolean relieMemesMatieres(RouteSession autre) {
        if (autre == null) return false;
        return (depart.equals(autre.depart) && arrivee.equals(autre.arrivee))
                || (depart.equals(autre.arrivee) && arrivee.equals(autre.depart));
    }

    public int getPoints() {
        return switch (longueur) {
            case 1 -> 1;
            case 2 -> 2;
            case 3 -> 4;
            case 4 -> 7;
            case 5 -> 10;
            case 6 -> 15;
            default -> 0;
        };
    }

    @Override
    public String toString() {
        String etat = proprietaire == null ? "Libre" : "Validée par " + proprietaire.getNom();
        String binome = estEnBinome ? " [Binôme]" : "";
        return depart.getNom() + " <-> " + arrivee.getNom()
                + " (L=" + longueur + ", " + couleurRessource + binome + ") - " + etat;
    }
}
