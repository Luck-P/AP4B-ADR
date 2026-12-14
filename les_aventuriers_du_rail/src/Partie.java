package fr.utbm.ap4b.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Orchestre le déroulement de la partie (tours, fin de partie et calcul des scores).
 */
public class Partie {
    private final List<JoueurEtudiant> joueurs;
    private final Plateau plateau;
    private int indexJoueurCourant;
    private boolean dernierTourDeclenche;
    private int toursRestantsDernierTour;
    private boolean scoresFinauxCalcules;

    public Partie() {
        this.joueurs = new ArrayList<>();
        this.plateau = new Plateau();
        this.indexJoueurCourant = 0;
        this.dernierTourDeclenche = false;
        this.toursRestantsDernierTour = 0;
        this.scoresFinauxCalcules = false;
    }

    public List<JoueurEtudiant> getJoueurs() { return joueurs; }
    public Plateau getPlateau() { return plateau; }
    public int getIndexJoueurCourant() { return indexJoueurCourant; }
    public boolean isDernierTourDeclenche() { return dernierTourDeclenche; }

    public JoueurEtudiant getJoueurCourant() {
        if (joueurs.isEmpty()) {
            return null;
        }
        return joueurs.get(indexJoueurCourant);
    }

    public void ajouterJoueur(JoueurEtudiant joueur) {
        if (joueur == null) {
            throw new IllegalArgumentException("Le joueur ne peut pas être null.");
        }
        if (joueurs.size() >= 5) {
            throw new IllegalStateException("Maximum 5 joueurs autorisés.");
        }
        joueurs.add(joueur);
    }

    public void demarrer() {
        if (joueurs.size() < 2 || joueurs.size() > 5) {
            throw new IllegalStateException("Une partie nécessite entre 2 et 5 étudiants.");
        }
        this.indexJoueurCourant = 0;
        this.dernierTourDeclenche = false;
        this.toursRestantsDernierTour = 0;
        this.scoresFinauxCalcules = false;

        plateau.initialiserPlateau();

        // Distribution initiale de 4 cartes Ressource par étudiant
        for (JoueurEtudiant joueur : joueurs) {
            for (int i = 0; i < 4; i++) {
                joueur.ajouterCarte(plateau.piocherCarte());
            }
        }
    }

    public CarteRessource piocherCarteCachee(JoueurEtudiant joueur) {
        CarteRessource carte = plateau.piocherCarte();
        if (carte != null) {
            joueur.ajouterCarte(carte);
        }
        return carte;
    }

    public CarteRessource piocherCarteVisible(JoueurEtudiant joueur, int index) {
        CarteRessource carte = plateau.piocherCarteVisible(index);
        if (carte != null) {
            joueur.ajouterCarte(carte);
        }
        return carte;
    }

    public boolean validerSession(JoueurEtudiant joueur, RouteSession session, List<CarteRessource> cartes) {
        if (joueur == null || session == null) {
            return false;
        }
        if (!plateau.estSessionDisponible(session, joueurs.size(), joueur)) {
            return false;
        }
        if (joueur.getHeuresRestantes() < session.getLongueur()) {
            return false;
        }
        if (!joueur.possedeCartesPourSession(session, cartes)) {
            return false;
        }

        joueur.retirerCartes(cartes);
        plateau.defausserCartes(cartes);
        joueur.depenserHeures(session.getLongueur());
        session.setProprietaire(joueur);
        joueur.ajouterPoints(session.getPoints());
        return true;
    }

    public List<TicketExamen> piocherTickets(JoueurEtudiant joueur) {
        return plateau.tirerTickets(3);
    }

    public void conserverTickets(JoueurEtudiant joueur, List<TicketExamen> choisis, List<TicketExamen> rendus) {
        if (choisis != null) {
            for (TicketExamen ticket : choisis) {
                joueur.ajouterTicket(ticket);
            }
        }
        plateau.remettreTicketsSousPioche(rendus);
    }

    public void tourSuivant() {
        if (joueurs.isEmpty() || estTerminee()) {
            return;
        }
        JoueurEtudiant courant = getJoueurCourant();
        if (!dernierTourDeclenche && courant.getHeuresRestantes() <= 2) {
            dernierTourDeclenche = true;
            toursRestantsDernierTour = joueurs.size();
        } else if (dernierTourDeclenche) {
            toursRestantsDernierTour--;
        }
        indexJoueurCourant = (indexJoueurCourant + 1) % joueurs.size();
    }

    public boolean estTerminee() {
        return dernierTourDeclenche && toursRestantsDernierTour <= 0;
    }

    public List<RouteSession> getSessionsDe(JoueurEtudiant joueur) {
        List<RouteSession> resultat = new ArrayList<>();
        for (RouteSession s : plateau.getRoutesSessions()) {
            if (joueur.equals(s.getProprietaire())) {
                resultat.add(s);
            }
        }
        return resultat;
    }

    public void calculerScoresFinaux() {
        if (scoresFinauxCalcules) {
            return;
        }
        scoresFinauxCalcules = true;

        Map<JoueurEtudiant, Integer> longueursMax = new HashMap<>();
        int maxGlobal = 0;

        for (JoueurEtudiant joueur : joueurs) {
            List<RouteSession> sessions = getSessionsDe(joueur);
            for (TicketExamen ticket : joueur.getTickets()) {
                boolean valide = ticket.verifierValidation(sessions);
                joueur.ajouterPoints(valide ? ticket.getPoints() : -ticket.getPoints());
            }
            int longueur = calculerCheminPlusLong(joueur);
            longueursMax.put(joueur, longueur);
            if (longueur > maxGlobal) {
                maxGlobal = longueur;
            }
        }

        // Bonus "Major de Promo" (+10 pts) pour le(s) chemin(s) continu(s) le(s) plus long(s)
        if (maxGlobal > 0) {
            for (JoueurEtudiant joueur : joueurs) {
                if (longueursMax.getOrDefault(joueur, 0) == maxGlobal) {
                    joueur.ajouterPoints(10);
                }
            }
        }
    }

    public int calculerCheminPlusLong(JoueurEtudiant joueur) {
        List<RouteSession> sessions = getSessionsDe(joueur);
        if (sessions.isEmpty()) {
            return 0;
        }
        Set<LieuMatiere> sommets = new HashSet<>();
        for (RouteSession s : sessions) {
            sommets.add(s.getDepart());
            sommets.add(s.getArrivee());
        }

        int maxLongueur = 0;
        Set<RouteSession> utilisees = new HashSet<>();
        for (LieuMatiere depart : sommets) {
            maxLongueur = Math.max(maxLongueur, dfsCheminPlusLong(depart, sessions, utilisees));
        }
        return maxLongueur;
    }

    private int dfsCheminPlusLong(LieuMatiere courant, List<RouteSession> sessions, Set<RouteSession> utilisees) {
        int best = 0;
        for (RouteSession s : sessions) {
            if (utilisees.contains(s)) {
                continue;
            }
            LieuMatiere suivant = null;
            if (s.getDepart().equals(courant)) {
                suivant = s.getArrivee();
            } else if (s.getArrivee().equals(courant)) {
                suivant = s.getDepart();
            }
            if (suivant != null) {
                utilisees.add(s);
                int candidat = s.getLongueur() + dfsCheminPlusLong(suivant, sessions, utilisees);
                if (candidat > best) {
                    best = candidat;
                }
                utilisees.remove(s);
            }
        }
        return best;
    }
}
