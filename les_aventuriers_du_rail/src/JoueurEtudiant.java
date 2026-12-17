package fr.utbm.ap4b.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente un joueur étudiant (équivalent de Joueur).
 */
public class JoueurEtudiant {
    public static final int HEURES_INITIALES = 20;

    private final String nom;
    private final CouleurJoueur couleurJoueur;
    private int score;
    private int heuresRestantes; // Adapté à 20 heures pour le plateau compact de 12 matières (ex-45 wagons)
    private final List<CarteRessource> main;
    private final List<TicketExamen> tickets;

    public JoueurEtudiant(String nom, CouleurJoueur couleurJoueur) {
        this.nom = nom;
        this.couleurJoueur = couleurJoueur;
        this.score = 0;
        this.heuresRestantes = HEURES_INITIALES;
        this.main = new ArrayList<>();
        this.tickets = new ArrayList<>();
    }

    public String getNom() { return nom; }
    public CouleurJoueur getCouleurJoueur() { return couleurJoueur; }
    public int getScore() { return score; }
    public int getHeuresRestantes() { return heuresRestantes; }
    public List<CarteRessource> getMain() { return main; }
    public List<TicketExamen> getTickets() { return tickets; }

    public void ajouterCarte(CarteRessource carte) {
        if (carte != null) {
            this.main.add(carte);
        }
    }

    public void retirerCartes(List<CarteRessource> cartes) {
        for (CarteRessource c : cartes) {
            this.main.remove(c);
        }
    }

    public void ajouterTicket(TicketExamen ticket) {
        if (ticket != null) {
            this.tickets.add(ticket);
        }
    }

    public void ajouterPoints(int points) {
        this.score += points;
    }

    public void depenserHeures(int nbHeures) {
        this.heuresRestantes -= nbHeures;
    }

    /**
     * Vérifie que les cartes sélectionnées appartiennent au joueur et couvrent le coût de la session.
     */
    public boolean possedeCartesPourSession(RouteSession session, List<CarteRessource> cartes) {
        if (session == null || cartes == null || cartes.size() != session.getLongueur()) {
            return false;
        }
        // Vérifier que chaque carte est bien dans la main du joueur (sans doublon d'instance)
        List<CarteRessource> copieMain = new ArrayList<>(this.main);
        for (CarteRessource c : cartes) {
            if (!copieMain.remove(c)) {
                return false;
            }
        }

        CouleurRessource requise = session.getCouleurRessource();
        if (requise != CouleurRessource.LIBRE) {
            for (CarteRessource c : cartes) {
                if (!c.estJoker() && c.getCouleurRessource() != requise) {
                    return false;
                }
            }
            return true;
        }

        // Si la session est LIBRE, toutes les cartes non-jokers doivent être du même type
        CouleurRessource couleurChoisie = null;
        for (CarteRessource c : cartes) {
            if (!c.estJoker()) {
                if (couleurChoisie == null) {
                    couleurChoisie = c.getCouleurRessource();
                } else if (c.getCouleurRessource() != couleurChoisie) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Sélectionne automatiquement un ensemble valide de cartes en main pour valider une session,
     * en utilisant un type de ressource donné (ou celui de la session) puis des jokers si besoin.
     * Retourne null si le joueur n'a pas assez de cartes.
     */
    public List<CarteRessource> selectionnerCartesPourSession(RouteSession session, CouleurRessource couleurPourLibre) {
        if (session == null) {
            return null;
        }
        CouleurRessource cible = session.getCouleurRessource() == CouleurRessource.LIBRE
                ? couleurPourLibre
                : session.getCouleurRessource();

        if (cible == null || cible == CouleurRessource.LIBRE) {
            return null;
        }

        List<CarteRessource> selection = new ArrayList<>();
        if (cible != CouleurRessource.COUP_DE_GENIE) {
            for (CarteRessource c : main) {
                if (c.getCouleurRessource() == cible && selection.size() < session.getLongueur()) {
                    selection.add(c);
                }
            }
        }
        for (CarteRessource c : main) {
            if (c.estJoker() && selection.size() < session.getLongueur()) {
                selection.add(c);
            }
        }

        return selection.size() == session.getLongueur() ? selection : null;
    }
}
