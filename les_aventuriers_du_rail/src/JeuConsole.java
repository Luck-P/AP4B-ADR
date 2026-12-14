package fr.utbm.ap4b;

import fr.utbm.ap4b.model.CarteRessource;
import fr.utbm.ap4b.model.CouleurJoueur;
import fr.utbm.ap4b.model.CouleurRessource;
import fr.utbm.ap4b.model.JoueurEtudiant;
import fr.utbm.ap4b.model.Partie;
import fr.utbm.ap4b.model.RouteSession;
import fr.utbm.ap4b.model.TicketExamen;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Interface console (sans GUI) permettant de jouer une partie complète en Séance 2.
 */
public class JeuConsole {
    private final Scanner scanner;
    private final Partie partie;

    public JeuConsole(Scanner scanner) {
        this.scanner = scanner;
        this.partie = new Partie();
    }

    public void lancer() {
        System.out.println("\n--- Configuration de la partie ---");
        int nbJoueurs = lireEntier("Nombre d'étudiants (2 à 5) : ", 2, 5);
        CouleurJoueur[] couleurs = CouleurJoueur.values();

        for (int i = 0; i < nbJoueurs; i++) {
            System.out.print("Nom de l'étudiant " + (i + 1) + " (" + couleurs[i] + ") : ");
            String nom = scanner.nextLine().trim();
            if (nom.isEmpty()) {
                nom = "Etudiant_" + (i + 1);
            }
            partie.ajouterJoueur(new JoueurEtudiant(nom, couleurs[i]));
        }

        partie.demarrer();

        // Choix initial des fiches d'Examen (min. 2 sur 4)
        for (JoueurEtudiant joueur : partie.getJoueurs()) {
            System.out.println("\n=== Choix initial des fiches d'Examen pour " + joueur.getNom() + " ===");
            List<TicketExamen> proposes = partie.getPlateau().tirerTickets(4);
            choisirTickets(joueur, proposes, 2);
        }

        // Boucle principale des tours
        while (!partie.estTerminee()) {
            JoueurEtudiant courant = partie.getJoueurCourant();
            System.out.println("\n====================================================");
            if (partie.isDernierTourDeclenche()) {
                System.out.println("[!] DERNIER TOUR DE RÉVISION AVANT LES PARTIELS !");
            }
            System.out.println("Tour de : " + courant.getNom() + " (" + courant.getCouleurJoueur() + ")");
            System.out.println("Score : " + courant.getScore() + " pts | Heures restantes : " + courant.getHeuresRestantes());
            afficherEtatCourant(courant);

            boolean actionReussie = false;
            while (!actionReussie) {
                System.out.println("\nActions possibles :");
                System.out.println("  1. Piocher des cartes Ressource");
                System.out.println("  2. Valider une session de révision");
                System.out.println("  3. Piocher de nouvelles fiches d'Examen");
                int choix = lireEntier("Votre choix (1-3) : ", 1, 3);

                actionReussie = switch (choix) {
                    case 1 -> actionPiocherCartes(courant);
                    case 2 -> actionValiderSession(courant);
                    case 3 -> actionPiocherTickets(courant);
                    default -> false;
                };
            }
            partie.tourSuivant();
        }

        partie.calculerScoresFinaux();
        afficherClassementFinal();
    }

    private void afficherEtatCourant(JoueurEtudiant joueur) {
        System.out.println("Cartes visibles :");
        List<CarteRessource> visibles = partie.getPlateau().getCartesVisibles();
        for (int i = 0; i < visibles.size(); i++) {
            System.out.println("  [" + i + "] " + visibles.get(i).getCouleurRessource());
        }

        Map<CouleurRessource, Integer> comptage = new EnumMap<>(CouleurRessource.class);
        for (CarteRessource c : joueur.getMain()) {
            comptage.merge(c.getCouleurRessource(), 1, Integer::sum);
        }
        System.out.println("Votre main (" + joueur.getMain().size() + " cartes) : " + comptage);

        System.out.println("Vos fiches d'Examen :");
        for (TicketExamen t : joueur.getTickets()) {
            System.out.println("  - " + t.getDepart() + " -> " + t.getArrivee() + " (" + t.getPoints() + " pts)");
        }
    }

    private boolean actionPiocherCartes(JoueurEtudiant joueur) {
        if (partie.getPlateau().getPiocheCartes().isEmpty()
                && partie.getPlateau().getDefausseCartes().isEmpty()
                && partie.getPlateau().getCartesVisibles().isEmpty()) {
            System.out.println("Plus aucune carte disponible !");
            return false;
        }

        for (int pioche = 1; pioche <= 2; pioche++) {
            final int numPioche = pioche;
            boolean piocheCacheeDispo = !partie.getPlateau().getPiocheCartes().isEmpty()
                    || !partie.getPlateau().getDefausseCartes().isEmpty();
            boolean visibleAutoriseDispo = partie.getPlateau().getCartesVisibles().stream()
                    .anyMatch(c -> numPioche == 1 || !c.estJoker());
            if (!piocheCacheeDispo && !visibleAutoriseDispo) {
                System.out.println("Plus aucune carte piochable pour la 2e pioche.");
                break;
            }
            System.out.println("\nPioche #" + pioche + " : [C] Pioche cachée, ou numéro [0.."
                    + (partie.getPlateau().getCartesVisibles().size() - 1) + "] en zone visible");
            List<CarteRessource> visibles = partie.getPlateau().getCartesVisibles();
            for (int i = 0; i < visibles.size(); i++) {
                System.out.println("  [" + i + "] " + visibles.get(i).getCouleurRessource());
            }
            System.out.print("Choix : ");
            String saisie = scanner.nextLine().trim().toUpperCase();

            if (saisie.equals("C")) {
                CarteRessource tiree = partie.piocherCarteCachee(joueur);
                if (tiree == null) {
                    System.out.println("La pioche cachée est vide.");
                    pioche--;
                    continue;
                }
                System.out.println("Vous avez pioché : " + tiree.getCouleurRessource());
            } else {
                try {
                    int idx = Integer.parseInt(saisie);
                    if (idx < 0 || idx >= visibles.size()) {
                        System.out.println("Indice invalide.");
                        pioche--;
                        continue;
                    }
                    CarteRessource cible = visibles.get(idx);
                    if (pioche == 2 && cible.estJoker()) {
                        System.out.println("Impossible de prendre un COUP_DE_GENIE visible en 2e carte !");
                        pioche--;
                        continue;
                    }
                    CarteRessource prise = partie.piocherCarteVisible(joueur, idx);
                    System.out.println("Vous avez pris : " + prise.getCouleurRessource());
                    if (prise.estJoker()) {
                        System.out.println("COUP_DE_GENIE pris face visible : fin du tour !");
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Saisie invalide.");
                    pioche--;
                }
            }
        }
        return true;
    }

    private boolean actionValiderSession(JoueurEtudiant joueur) {
        List<RouteSession> disponibles = new ArrayList<>();
        int nbJoueurs = partie.getJoueurs().size();
        for (RouteSession s : partie.getPlateau().getRoutesSessions()) {
            if (partie.getPlateau().estSessionDisponible(s, nbJoueurs, joueur)) {
                disponibles.add(s);
            }
        }

        if (disponibles.isEmpty()) {
            System.out.println("Aucune session disponible.");
            return false;
        }

        System.out.println("\nSessions disponibles :");
        for (int i = 0; i < disponibles.size(); i++) {
            System.out.println("  [" + i + "] " + disponibles.get(i));
        }
        System.out.println("  [-1] Annuler");
        int idx = lireEntier("Choisissez une session : ", -1, disponibles.size() - 1);
        if (idx == -1) {
            return false;
        }

        RouteSession session = disponibles.get(idx);
        CouleurRessource couleurPourLibre = null;
        if (session.getCouleurRessource() == CouleurRessource.LIBRE) {
            System.out.println("Session LIBRE — avec quel type de ressource payer ?");
            CouleurRessource[] types = CouleurRessource.values();
            for (int i = 0; i < types.length; i++) {
                if (types[i] != CouleurRessource.LIBRE) {
                    System.out.println("  [" + i + "] " + types[i]);
                }
            }
            int cIdx = lireEntier("Indice du type de ressource : ", 0, types.length - 1);
            couleurPourLibre = types[cIdx];
        }

        List<CarteRessource> cartes = joueur.selectionnerCartesPourSession(session, couleurPourLibre);
        if (cartes == null || !partie.validerSession(joueur, session, cartes)) {
            System.out.println("Ressources ou heures insuffisantes pour valider cette session.");
            return false;
        }

        System.out.println("Session validée ! +" + session.getPoints() + " pts.");
        return true;
    }

    private boolean actionPiocherTickets(JoueurEtudiant joueur) {
        List<TicketExamen> proposes = partie.piocherTickets(joueur);
        if (proposes.isEmpty()) {
            System.out.println("La pioche de fiches d'Examen est vide !");
            return false;
        }
        choisirTickets(joueur, proposes, 1);
        return true;
    }

    private void choisirTickets(JoueurEtudiant joueur, List<TicketExamen> proposes, int minimum) {
        for (int i = 0; i < proposes.size(); i++) {
            TicketExamen t = proposes.get(i);
            System.out.println("  [" + i + "] " + t.getDepart() + " -> " + t.getArrivee() + " (" + t.getPoints() + " pts)");
        }
        while (true) {
            System.out.print("Indices à garder séparés par des espaces (min " + minimum + ") : ");
            String ligne = scanner.nextLine().trim();
            List<TicketExamen> choisis = new ArrayList<>();
            boolean valide = true;
            if (!ligne.isEmpty()) {
                for (String token : ligne.split("\\s+")) {
                    try {
                        int idx = Integer.parseInt(token);
                        if (idx >= 0 && idx < proposes.size() && !choisis.contains(proposes.get(idx))) {
                            choisis.add(proposes.get(idx));
                        } else {
                            valide = false;
                        }
                    } catch (NumberFormatException e) {
                        valide = false;
                    }
                }
            }
            if (valide && choisis.size() >= minimum) {
                List<TicketExamen> rendus = new ArrayList<>(proposes);
                rendus.removeAll(choisis);
                partie.conserverTickets(joueur, choisis, rendus);
                return;
            }
            System.out.println("Sélection invalide, veuillez conserver au moins " + minimum + " fiche(s).");
        }
    }

    private void afficherClassementFinal() {
        System.out.println("\n================ RÉSULTATS FINAUX ================");
        List<JoueurEtudiant> classement = new ArrayList<>(partie.getJoueurs());
        classement.sort((a, b) -> Integer.compare(b.getScore(), a.getScore()));

        for (int i = 0; i < classement.size(); i++) {
            JoueurEtudiant j = classement.get(i);
            int plusLong = partie.calculerCheminPlusLong(j);
            System.out.println((i + 1) + ". " + j.getNom() + " : " + j.getScore()
                    + " pts (plus long enchaînement = " + plusLong + ")");
            for (TicketExamen t : j.getTickets()) {
                String statut = t.isEstRealise() ? "VALIDÉ (+" + t.getPoints() + ")" : "ÉCHOUÉ (-" + t.getPoints() + ")";
                System.out.println("     * " + t.getDepart() + " -> " + t.getArrivee() + " : " + statut);
            }
        }
    }

    private int lireEntier(String invite, int min, int max) {
        while (true) {
            System.out.print(invite);
            try {
                int val = Integer.parseInt(scanner.nextLine().trim());
                if (val >= min && val <= max) {
                    return val;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Veuillez entrer un entier entre " + min + " et " + max + ".");
        }
    }
}
