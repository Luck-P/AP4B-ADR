package fr.utbm.ap4b.model;

import java.util.ArrayList;
import java.util.Collections;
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
        lieuxMatieres.clear();
        routesSessions.clear();
        piocheCartes.clear();
        defausseCartes.clear();
        cartesVisibles.clear();
        piocheTickets.clear();

        // 1. Création des matières UTBM (sommets du graphe)
        LieuMatiere maths = ajouterMatiere("Maths");
        LieuMatiere physique = ajouterMatiere("Physique");
        LieuMatiere anglais = ajouterMatiere("Anglais");
        LieuMatiere ap4b = ajouterMatiere("AP4B");
        LieuMatiere algo = ajouterMatiere("Algo");
        LieuMatiere bdd = ajouterMatiere("BDD");
        LieuMatiere reseaux = ajouterMatiere("Réseaux");
        LieuMatiere systeme = ajouterMatiere("Système");
        LieuMatiere elec = ajouterMatiere("Électronique");
        LieuMatiere meca = ajouterMatiere("Mécanique");
        LieuMatiere management = ajouterMatiere("Management");
        LieuMatiere projet = ajouterMatiere("Projet");

        // 2. Création des sessions de révision (arêtes, certaines en binôme = doubles)
        ajouterSessionSimple(maths, physique, 3, CouleurRessource.ANNALES);
        ajouterSessionSimple(maths, algo, 2, CouleurRessource.FICHE_TD);
        ajouterSessionSimple(maths, elec, 4, CouleurRessource.COURS_PAPIER);
        ajouterSessionBinome(maths, ap4b, 3, CouleurRessource.ENTRAIDE, CouleurRessource.TUTORAT);

        ajouterSessionSimple(physique, meca, 2, CouleurRessource.FICHE_SYNTHESE);
        ajouterSessionSimple(physique, elec, 3, CouleurRessource.DIAPORAMA);
        ajouterSessionSimple(meca, projet, 5, CouleurRessource.LIBRE);

        ajouterSessionBinome(algo, ap4b, 2, CouleurRessource.LIBRE, CouleurRessource.ASSISTANT_IA);
        ajouterSessionSimple(algo, bdd, 3, CouleurRessource.FICHE_TD);
        ajouterSessionSimple(ap4b, projet, 4, CouleurRessource.ENTRAIDE);
        ajouterSessionSimple(ap4b, systeme, 3, CouleurRessource.COURS_PAPIER);

        ajouterSessionSimple(bdd, reseaux, 2, CouleurRessource.DIAPORAMA);
        ajouterSessionSimple(bdd, management, 4, CouleurRessource.LIBRE);
        ajouterSessionBinome(systeme, reseaux, 2, CouleurRessource.ANNALES, CouleurRessource.ASSISTANT_IA);
        ajouterSessionSimple(systeme, elec, 4, CouleurRessource.TUTORAT);

        ajouterSessionSimple(anglais, management, 2, CouleurRessource.DIAPORAMA);
        ajouterSessionSimple(anglais, projet, 3, CouleurRessource.FICHE_SYNTHESE);
        ajouterSessionSimple(anglais, reseaux, 5, CouleurRessource.LIBRE);
        ajouterSessionSimple(management, projet, 2, CouleurRessource.ENTRAIDE);
        ajouterSessionSimple(meca, anglais, 6, CouleurRessource.LIBRE);

        // 3. Création des 110 cartes Ressource (12 x 8 types + 14 COUP_DE_GENIE)
        for (CouleurRessource type : CouleurRessource.values()) {
            if (type == CouleurRessource.LIBRE) {
                continue;
            }
            int quantite = (type == CouleurRessource.COUP_DE_GENIE) ? 14 : 12;
            for (int i = 0; i < quantite; i++) {
                piocheCartes.add(new CarteRessource(type));
            }
        }
        Collections.shuffle(piocheCartes);

        // 4. Création des 25 fiches d'Examen (garantit la distribution initiale 4/joueur jusqu'à 5 joueurs)
        piocheTickets.add(new TicketExamen(maths, projet, 9));
        piocheTickets.add(new TicketExamen(physique, reseaux, 10));
        piocheTickets.add(new TicketExamen(meca, management, 11));
        piocheTickets.add(new TicketExamen(elec, anglais, 10));
        piocheTickets.add(new TicketExamen(algo, management, 7));
        piocheTickets.add(new TicketExamen(maths, bdd, 6));
        piocheTickets.add(new TicketExamen(physique, ap4b, 8));
        piocheTickets.add(new TicketExamen(systeme, projet, 7));
        piocheTickets.add(new TicketExamen(meca, bdd, 12));
        piocheTickets.add(new TicketExamen(elec, projet, 8));
        piocheTickets.add(new TicketExamen(anglais, maths, 9));
        piocheTickets.add(new TicketExamen(reseaux, meca, 13));
        piocheTickets.add(new TicketExamen(ap4b, anglais, 6));
        piocheTickets.add(new TicketExamen(bdd, elec, 8));
        piocheTickets.add(new TicketExamen(algo, physique, 5));
        piocheTickets.add(new TicketExamen(ap4b, reseaux, 5));
        piocheTickets.add(new TicketExamen(maths, meca, 5));
        piocheTickets.add(new TicketExamen(algo, projet, 6));
        piocheTickets.add(new TicketExamen(anglais, bdd, 6));
        piocheTickets.add(new TicketExamen(physique, systeme, 7));
        piocheTickets.add(new TicketExamen(maths, reseaux, 7));
        piocheTickets.add(new TicketExamen(ap4b, meca, 8));
        piocheTickets.add(new TicketExamen(bdd, physique, 8));
        piocheTickets.add(new TicketExamen(algo, anglais, 9));
        piocheTickets.add(new TicketExamen(management, elec, 12));
        Collections.shuffle(piocheTickets);

        // 5. Mise en place des 5 cartes face visible
        for (int i = 0; i < 5; i++) {
            CarteRessource c = piocherCarte();
            if (c != null) {
                cartesVisibles.add(c);
            }
        }
        verifierTroisCoupsDeGenie();
    }

    private LieuMatiere ajouterMatiere(String nom) {
        LieuMatiere m = new LieuMatiere(nom);
        lieuxMatieres.add(m);
        return m;
    }

    private void ajouterSessionSimple(LieuMatiere a, LieuMatiere b, int longueur, CouleurRessource couleur) {
        routesSessions.add(new RouteSession(a, b, longueur, couleur, false));
    }

    private void ajouterSessionBinome(LieuMatiere a, LieuMatiere b, int longueur,
                                      CouleurRessource c1, CouleurRessource c2) {
        routesSessions.add(new RouteSession(a, b, longueur, c1, true));
        routesSessions.add(new RouteSession(a, b, longueur, c2, true));
    }

    public CarteRessource piocherCarte() {
        if (piocheCartes.isEmpty()) {
            recyclerDefausse();
        }
        if (piocheCartes.isEmpty()) {
            return null;
        }
        return piocheCartes.remove(piocheCartes.size() - 1);
    }

    public CarteRessource piocherCarteVisible(int index) {
        if (index < 0 || index >= cartesVisibles.size()) {
            return null;
        }
        CarteRessource choisie = cartesVisibles.remove(index);
        CarteRessource remplacante = piocherCarte();
        if (remplacante != null) {
            cartesVisibles.add(index, remplacante);
        }
        verifierTroisCoupsDeGenie();
        return choisie;
    }

    public void defausserCartes(List<CarteRessource> cartes) {
        if (cartes != null) {
            defausseCartes.addAll(cartes);
        }
    }

    public void recyclerDefausse() {
        if (defausseCartes.isEmpty()) {
            return;
        }
        piocheCartes.addAll(defausseCartes);
        defausseCartes.clear();
        Collections.shuffle(piocheCartes);
    }

    public void verifierTroisCoupsDeGenie() {
        int securite = 0;
        while (compterJokersVisibles() >= 3 && securite < 10) {
            if (!peutRenouvelerSansBoucle()) {
                break;
            }
            defausseCartes.addAll(cartesVisibles);
            cartesVisibles.clear();
            for (int i = 0; i < 5; i++) {
                CarteRessource c = piocherCarte();
                if (c != null) {
                    cartesVisibles.add(c);
                }
            }
            securite++;
        }
    }

    private long compterJokersVisibles() {
        return cartesVisibles.stream().filter(CarteRessource::estJoker).count();
    }

    private boolean peutRenouvelerSansBoucle() {
        long nonJokers = piocheCartes.stream().filter(c -> !c.estJoker()).count()
                + defausseCartes.stream().filter(c -> !c.estJoker()).count()
                + cartesVisibles.stream().filter(c -> !c.estJoker()).count();
        return nonJokers >= 3;
    }

    public List<TicketExamen> tirerTickets(int nb) {
        List<TicketExamen> tires = new ArrayList<>();
        for (int i = 0; i < nb && !piocheTickets.isEmpty(); i++) {
            tires.add(piocheTickets.remove(piocheTickets.size() - 1));
        }
        return tires;
    }

    public void remettreTicketsSousPioche(List<TicketExamen> tickets) {
        if (tickets == null) {
            return;
        }
        for (TicketExamen t : tickets) {
            piocheTickets.add(0, t);
        }
    }

    public boolean estSessionDisponible(RouteSession session, int nbJoueurs) {
        return estSessionDisponible(session, nbJoueurs, null);
    }

    public boolean estSessionDisponible(RouteSession session, int nbJoueurs, JoueurEtudiant joueur) {
        if (session == null || !session.estDisponible()) {
            return false;
        }
        if (!session.isEstEnBinome()) {
            return true;
        }
        for (RouteSession autre : routesSessions) {
            if (autre != session && autre.relieMemesMatieres(session) && !autre.estDisponible()) {
                if (nbJoueurs <= 3) {
                    return false;
                }
                if (joueur != null && joueur.equals(autre.getProprietaire())) {
                    return false;
                }
            }
        }
        return true;
    }
}
