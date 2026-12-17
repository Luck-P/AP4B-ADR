package fr.utbm.ap4b;

import fr.utbm.ap4b.model.CarteRessource;
import fr.utbm.ap4b.model.CouleurJoueur;
import fr.utbm.ap4b.model.CouleurRessource;
import fr.utbm.ap4b.model.JoueurEtudiant;
import fr.utbm.ap4b.model.LieuMatiere;
import fr.utbm.ap4b.model.Partie;
import fr.utbm.ap4b.model.Plateau;
import fr.utbm.ap4b.model.RouteSession;
import fr.utbm.ap4b.model.TicketExamen;

import java.util.List;

/**
 * Suite de tests unitaires et d'intégration en console pour valider le cœur logique (Séance 2).
 */
public class TestCoeurLogique {

    public static void main(String[] args) {
        executerTousLesTests();
    }

    public static void executerTousLesTests() {
        System.out.println("=== Exécution des tests du cœur logique (Séance 2) ===");
        testInitialisationEtDistribution();
        testRegleTroisCoupsDeGenie();
        testValidationSessionEtBinome();
        testGestionToursEtDernierTour();
        testCalculScoresEtMajorDePromo();
        System.out.println("=== TOUS LES TESTS SONT PASSÉS AVEC SUCCÈS (5/5) ===");
    }

    private static void testInitialisationEtDistribution() {
        Partie partie = new Partie();
        JoueurEtudiant alice = new JoueurEtudiant("Alice", CouleurJoueur.BLEU);
        JoueurEtudiant bob = new JoueurEtudiant("Bob", CouleurJoueur.ROUGE);
        partie.ajouterJoueur(alice);
        partie.ajouterJoueur(bob);
        partie.demarrer();

        Plateau plateau = partie.getPlateau();
        verifier(plateau.getLieuxMatieres().size() == 12, "Le plateau doit contenir 12 matières.");
        verifier(plateau.getPiocheTickets().size() == 25, "Le paquet de fiches d'Examen doit contenir 25 fiches.");
        verifier(plateau.getCartesVisibles().size() == 5, "5 cartes doivent être visibles au départ.");
        verifier(alice.getMain().size() == 4 && bob.getMain().size() == 4, "Chaque joueur reçoit 4 cartes.");
        verifier(alice.getHeuresRestantes() == JoueurEtudiant.HEURES_INITIALES,
                "Chaque joueur démarre avec 20 heures.");

        int totalCartes = plateau.getPiocheCartes().size()
                + plateau.getDefausseCartes().size()
                + plateau.getCartesVisibles().size()
                + alice.getMain().size()
                + bob.getMain().size();
        verifier(totalCartes == 110, "Le paquet total doit contenir exactement 110 cartes.");
        System.out.println("[OK] testInitialisationEtDistribution");
    }

    private static void testRegleTroisCoupsDeGenie() {
        Plateau plateau = new Plateau();
        plateau.initialiserPlateau();
        plateau.getCartesVisibles().clear();
        plateau.getCartesVisibles().add(new CarteRessource(CouleurRessource.COUP_DE_GENIE));
        plateau.getCartesVisibles().add(new CarteRessource(CouleurRessource.COUP_DE_GENIE));
        plateau.getCartesVisibles().add(new CarteRessource(CouleurRessource.COUP_DE_GENIE));
        plateau.getCartesVisibles().add(new CarteRessource(CouleurRessource.ANNALES));
        plateau.getCartesVisibles().add(new CarteRessource(CouleurRessource.TUTORAT));

        plateau.verifierTroisCoupsDeGenie();
        long jokersRestants = plateau.getCartesVisibles().stream().filter(CarteRessource::estJoker).count();
        verifier(jokersRestants < 3, "La zone visible doit être renouvelée s'il y a >= 3 COUP_DE_GENIE.");
        verifier(plateau.getDefausseCartes().size() >= 5, "Les 5 anciennes cartes visibles doivent être défaussées.");
        System.out.println("[OK] testRegleTroisCoupsDeGenie");
    }

    private static void testValidationSessionEtBinome() {
        // Test 1 : 2 joueurs -> la 2e voie d'une session en binôme est bloquée
        Partie partie2J = new Partie();
        JoueurEtudiant alice = new JoueurEtudiant("Alice", CouleurJoueur.BLEU);
        JoueurEtudiant bob = new JoueurEtudiant("Bob", CouleurJoueur.ROUGE);
        partie2J.ajouterJoueur(alice);
        partie2J.ajouterJoueur(bob);
        partie2J.demarrer();

        List<RouteSession> binomes = partie2J.getPlateau().getRoutesSessions().stream()
                .filter(RouteSession::isEstEnBinome)
                .toList();
        RouteSession voie1 = binomes.get(0);
        RouteSession voie2 = binomes.stream()
                .filter(s -> s != voie1 && s.relieMemesMatieres(voie1))
                .findFirst()
                .orElseThrow();

        // Donner à Alice exactement les cartes nécessaires pour voie1
        alice.getMain().clear();
        CouleurRessource couleur1 = voie1.getCouleurRessource() == CouleurRessource.LIBRE
                ? CouleurRessource.ANNALES : voie1.getCouleurRessource();
        for (int i = 0; i < voie1.getLongueur() - 1; i++) {
            alice.ajouterCarte(new CarteRessource(couleur1));
        }
        alice.ajouterCarte(new CarteRessource(CouleurRessource.COUP_DE_GENIE)); // Test paiement avec joker

        List<CarteRessource> selection = alice.selectionnerCartesPourSession(voie1, couleur1);
        verifier(partie2J.validerSession(alice, voie1, selection), "Alice doit pouvoir valider voie1.");
        verifier(alice.getScore() == voie1.getPoints(), "Le score d'Alice doit augmenter.");
        verifier(alice.getHeuresRestantes() == JoueurEtudiant.HEURES_INITIALES - voie1.getLongueur(),
                "Les heures doivent être dépensées.");
        verifier(!partie2J.getPlateau().estSessionDisponible(voie2, 2, bob),
                "À 2 joueurs, voie2 doit être bloquée pour Bob.");

        // Test 2 : 4 joueurs -> voie2 est ouverte pour un autre joueur, mais pas pour Alice
        verifier(partie2J.getPlateau().estSessionDisponible(voie2, 4, bob),
                "À 4 joueurs, voie2 doit être disponible pour Bob.");
        verifier(!partie2J.getPlateau().estSessionDisponible(voie2, 4, alice),
                "Un même joueur ne peut pas prendre les deux voies d'une session en binôme.");
        System.out.println("[OK] testValidationSessionEtBinome");
    }

    private static void testGestionToursEtDernierTour() {
        Partie partie = new Partie();
        JoueurEtudiant alice = new JoueurEtudiant("Alice", CouleurJoueur.BLEU);
        JoueurEtudiant bob = new JoueurEtudiant("Bob", CouleurJoueur.ROUGE);
        partie.ajouterJoueur(alice);
        partie.ajouterJoueur(bob);
        partie.demarrer();

        alice.depenserHeures(JoueurEtudiant.HEURES_INITIALES - 2); // il reste 2 heures à Alice -> déclenche le dernier tour
        partie.tourSuivant(); // fin du tour d'Alice
        verifier(partie.isDernierTourDeclenche(), "Le dernier tour doit être déclenché à <= 2 heures.");
        verifier(!partie.estTerminee(), "La partie ne doit pas finir immédiatement : Bob et Alice ont 1 dernier tour.");
        verifier(partie.getJoueurCourant() == bob, "C'est au tour de Bob.");

        partie.tourSuivant(); // dernier tour de Bob
        verifier(!partie.estTerminee(), "Alice doit encore jouer son tout dernier tour.");
        verifier(partie.getJoueurCourant() == alice, "C'est au dernier tour d'Alice.");

        partie.tourSuivant(); // dernier tour d'Alice
        verifier(partie.estTerminee(), "La partie doit être terminée après le dernier tour d'Alice.");
        System.out.println("[OK] testGestionToursEtDernierTour");
    }

    private static void testCalculScoresEtMajorDePromo() {
        Partie partie = new Partie();
        JoueurEtudiant alice = new JoueurEtudiant("Alice", CouleurJoueur.BLEU);
        JoueurEtudiant bob = new JoueurEtudiant("Bob", CouleurJoueur.ROUGE);
        partie.ajouterJoueur(alice);
        partie.ajouterJoueur(bob);
        partie.demarrer();

        LieuMatiere a = new LieuMatiere("Maths");
        LieuMatiere b = new LieuMatiere("Algo");
        LieuMatiere c = new LieuMatiere("AP4B");
        LieuMatiere d = new LieuMatiere("Projet");

        RouteSession s1 = new RouteSession(a, b, 2, CouleurRessource.ANNALES, false);
        RouteSession s2 = new RouteSession(b, c, 3, CouleurRessource.TUTORAT, false);
        RouteSession s3 = new RouteSession(c, d, 2, CouleurRessource.ENTRAIDE, false);
        s1.setProprietaire(alice);
        s2.setProprietaire(alice);
        s3.setProprietaire(bob);
        partie.getPlateau().getRoutesSessions().clear();
        partie.getPlateau().getRoutesSessions().addAll(List.of(s1, s2, s3));

        // Ticket réussi pour Alice (Maths -> AP4B via Algo, longueur totale 5)
        alice.ajouterTicket(new TicketExamen(a, c, 8));
        // Ticket échoué pour Bob (Maths -> Projet alors qu'il n'a que AP4B -> Projet)
        bob.ajouterTicket(new TicketExamen(a, d, 6));

        partie.calculerScoresFinaux();
        verifier(partie.calculerCheminPlusLong(alice) == 5, "Le chemin d'Alice doit valoir 5.");
        verifier(partie.calculerCheminPlusLong(bob) == 2, "Le chemin de Bob doit valoir 2.");
        verifier(alice.getScore() == 8 + 10, "Alice doit avoir +8 (ticket) +10 (Major de Promo) = 18.");
        verifier(bob.getScore() == -6, "Bob doit avoir -6 (ticket échoué).");
        System.out.println("[OK] testCalculScoresEtMajorDePromo");
    }

    private static void verifier(boolean condition, String messageErreur) {
        if (!condition) {
            throw new AssertionError("Échec du test : " + messageErreur);
        }
    }
}
