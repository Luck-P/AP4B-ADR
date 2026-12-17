# PROJET AP4B — *Les Aventuriers des Partiels* (Édition UTBM)

Adaptation thématique du jeu de société *Les Aventuriers du Rail* autour de la semaine de révisions et de la réussite aux examens, réalisée dans le cadre de l'UV **AP4B (Automne 2026 — UTBM)**.

- **Étudiant 1 :** Luck Poyet
- **Étudiant 2 :** Elie Fabre

---

## 1. Principe et adaptation thématique

Les `2` à `5` joueurs incarnent des étudiants (`JoueurEtudiant`) qui doivent valider des sessions de révision (`RouteSession`) reliant différentes matières (`LieuMatiere` : *Maths, Physique, Anglais, AP4B, Algo, BDD, Réseaux, Système, Électronique, Mécanique, Management, Projet*) afin de compléter leurs fiches d'Examen (`TicketExamen`, `25` fiches) avant la fin de leurs `20` heures de concentration (`heuresRestantes`).

- **8 ressources d'étude (`CouleurRessource`) :** `ANNALES`, `FICHE_SYNTHESE`, `DIAPORAMA`, `COURS_PAPIER`, `ENTRAIDE`, `FICHE_TD`, `ASSISTANT_IA`, `TUTORAT`
- **Session libre :** `LIBRE` (ex-route grise)
- **Joker :** `COUP_DE_GENIE` (ex-locomotive)
- **Règles détaillées :** voir [les_aventuriers_du_rail/rules.md](les_aventuriers_du_rail/rules.md)

---

## 2. Structure du dépôt

```text
projet/
├── README.md
├── Règle du jeu.pdf                  # Règles officielles du jeu de base
├── Sujet_Projet_AP4B_A26.pdf         # Consignes du projet AP4B
└── les_aventuriers_du_rail/
    ├── aventuriers_des_partiels.jar  # Exécutable Java (mode console & tests)
    ├── rules.md                      # Règles adaptées au thème UTBM
    ├── src/                          # Code source Java (JDK 21)
    │   ├── Main.java
    │   ├── JeuConsole.java
    │   ├── TestCoeurLogique.java
    │   ├── Partie.java
    │   ├── Plateau.java
    │   ├── JoueurEtudiant.java
    │   ├── LieuMatiere.java
    │   ├── RouteSession.java
    │   ├── CarteRessource.java
    │   ├── TicketExamen.java
    │   ├── CouleurRessource.java
    │   └── CouleurJoueur.java
    └── uml/                          # Conception UML (Mermaid)
        ├── diagramme_cas_utilisation.md
        ├── diagramme_classes_v1.md
        ├── diagramme_classes_v2.md
        ├── diagramme_classes_detaille.md
        ├── diagramme_sequence.md
        └── diagramme_etats_transitions.md
```

---

## 3. Lancer le programme (`.jar`)

Depuis la racine du projet :

- **Menu interactif (jouer en console ou lancer les tests) :**
  ```powershell
  java -jar les_aventuriers_du_rail/aventuriers_des_partiels.jar
  ```
- **Exécuter directement la suite de tests du cœur logique :**
  ```powershell
  java -jar les_aventuriers_du_rail/aventuriers_des_partiels.jar --test
  ```

---

## 4. Recompiler depuis les sources (si le code change)

Depuis le dossier `les_aventuriers_du_rail/` :

```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out fr.utbm.ap4b.Main
```

Pour régénérer le `.jar` exécutable :

```powershell
jar --create --file aventuriers_des_partiels.jar --main-class fr.utbm.ap4b.Main -C out .
```

---

## 5. Avancement

- **Séance 1 :** ✅ Règles adaptées, cas d'utilisation, diagramme de classes initial, squelette Java
- **Séance 2 :** ✅ Diagrammes de séquence, d'états-transitions et de classes détaillé, cœur logique + mode console et tests automatiques
- **Séance 3 :** ⏳ Rapport de conception (PDF) et interface graphique (GUI)
