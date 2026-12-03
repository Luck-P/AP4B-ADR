package fr.utbm.ap4b;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Projet AP4B : Les Aventuriers des Partiels - Edition UTBM ===");

        if (args.length > 0 && args[0].equalsIgnoreCase("--test")) {
            TestCoeurLogique.executerTousLesTests();
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("1. Lancer une partie en mode console");
            System.out.println("2. Exécuter les tests automatiques du cœur logique");
            System.out.print("Choix : ");
            String choix = scanner.nextLine().trim();

            if (choix.equals("2")) {
                TestCoeurLogique.executerTousLesTests();
            } else {
                JeuConsole jeu = new JeuConsole(scanner);
                jeu.lancer();
            }
        }
    }
}
