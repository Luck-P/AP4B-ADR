package fr.utbm.ap4b.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Orchestre le déroulement de la partie (tours, fin de partie et calcul des scores).
 */
public class Partie {
    private final List<JoueurEtudiant> joueurs;
    private final Plateau plateau;
    private int indexJoueurCourant;
    private boolean dernierTourDeclenche;

    public Partie() {
        this.joueurs = new ArrayList<>();
        this.plateau = new Plateau();
        this.indexJoueurCourant = 0;
        this.dernierTourDeclenche = false;
    }

    public List<JoueurEtudiant> getJoueurs() { return joueurs; }
    public Plateau getPlateau() { return plateau; }
    public int getIndexJoueurCourant() { return indexJoueurCourant; }
    public boolean isDernierTourDeclenche() { return dernierTourDeclenche; }

    public void demarrer() {
        plateau.initialiserPlateau();
    }

    public void tourSuivant() {
        if (joueurs.isEmpty()) {
            return;
        }
        JoueurEtudiant courant = joueurs.get(indexJoueurCourant);
        if (courant.getHeuresRestantes() <= 2) {
            dernierTourDeclenche = true;
        }
        indexJoueurCourant = (indexJoueurCourant + 1) % joueurs.size();
    }

    public void calculerScoresFinaux() {
        // À compléter en Séance 2 : validation des TicketExamen + bonus Major de Promo (+10 pts)
    }
}
