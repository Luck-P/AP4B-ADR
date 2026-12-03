package fr.utbm.ap4b.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Gère le plateau de jeu (matières, sessions de révision, pioches et zone visible).
 */
public class Plateau {
    private final List<LieuMatiere> lieuxMatieres;
    private final List<RouteSession> routesSessions;
    private final List<CarteRessource> piocheCartes;
    private final List<CarteRessource> defausseCartes;
    private final List<CarteRessource> cartesVisibles;
    private final List<TicketExamen> piocheTickets;

    public Plateau() {
        this.lieuxMatieres = new ArrayList<>();
        this.routesSessions = new ArrayList<>();
        this.piocheCartes = new ArrayList<>();
        this.defausseCartes = new ArrayList<>();
        this.cartesVisibles = new ArrayList<>();
        this.piocheTickets = new ArrayList<>();
    }

    public List<LieuMatiere> getLieuxMatieres() { return lieuxMatieres; }
    public List<RouteSession> getRoutesSessions() { return routesSessions; }
    public List<CarteRessource> getPiocheCartes() { return piocheCartes; }
    public List<CarteRessource> getDefausseCartes() { return defausseCartes; }
    public List<CarteRessource> getCartesVisibles() { return cartesVisibles; }
    public List<TicketExamen> getPiocheTickets() { return piocheTickets; }

    public void initialiserPlateau() {
        // À compléter en Séance 2 : création des matières, sessions, pioches et cartes visibles
    }

    public CarteRessource piocherCarte() {
        if (piocheCartes.isEmpty()) {
            return null;
        }
        return piocheCartes.remove(piocheCartes.size() - 1);
    }

    public void verifierTroisCoupsDeGenie() {
        long nbJokers = cartesVisibles.stream().filter(CarteRessource::estJoker).count();
        if (nbJokers >= 3) {
            defausseCartes.addAll(cartesVisibles);
            cartesVisibles.clear();
            for (int i = 0; i < 5 && !piocheCartes.isEmpty(); i++) {
                cartesVisibles.add(piocherCarte());
            }
        }
    }
}
