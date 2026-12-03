package fr.utbm.ap4b;

import fr.utbm.ap4b.model.Partie;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Projet AP4B : Les Aventuriers des Partiels - Edition UTBM ===");
        Partie partie = new Partie();
        partie.demarrer();
        System.out.println("Squelette du projet initialise avec succes !");
    }
}
