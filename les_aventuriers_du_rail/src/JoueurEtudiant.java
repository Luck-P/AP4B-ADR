package fr.utbm.ap4b.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente un joueur étudiant (équivalent de Joueur).
 */
public class JoueurEtudiant {
    private final String nom;
    private final CouleurJoueur couleurJoueur;
    private int score;
    private int heuresRestantes; // Équivalent des 45 wagons d'origine
    private final List<CarteRessource> main;
    private final List<TicketExamen> tickets;

    public JoueurEtudiant(String nom, CouleurJoueur couleurJoueur) {
        this.nom = nom;
        this.couleurJoueur = couleurJoueur;
        this.score = 0;
        this.heuresRestantes = 45;
        this.main = new ArrayList<>();
        this.tickets = new ArrayList<>();
    }

    public String getNom() { return nom; }
    public CouleurJoueur getCouleurJoueur() { return couleurJoueur; }
    public int getScore() { return score; }
    public int getHeuresRestantes() { return heuresRestantes; }
    public List<CarteRessource> getMain() { return main; }
    public List<TicketExamen> getTickets() { return tickets; }

    public void ajouterPoints(int points) {
        this.score += points;
    }

    public void depenserHeures(int nbHeures) {
        this.heuresRestantes -= nbHeures;
    }
}
