# Règles du jeu — Les Aventuriers des Partiels (Adaptation AP4B / UTBM)

> Adaptation thématique des *Aventuriers du Rail* autour de la semaine de révisions et de la réussite aux examens.  
> Les noms entre parenthèses indiquent la correspondance exacte avec les classes du code Java.

---

## 1. Configuration et État Initial
- **Étudiants (`JoueurEtudiant`) :** `2` à `5` joueurs, identifiés par une couleur (`CouleurJoueur` : `BLEU`, `ROUGE`, `VERT`, `JAUNE`, `VIOLET`).
  - Chaque étudiant commence avec **`0` point**, **`20` heures de concentration** (`heuresRestantes`, adaptées depuis les 45 wagons au format compact du plateau de 12 matières), **`4` cartes Ressource** (`CarteRessource`) et **`4` fiches d'Examen** (`TicketExamen` parmi une pioche de `25` fiches, dont au moins **`2`** doivent être conservées).
- **Cartes Ressource (`CarteRessource` / `CouleurRessource`, 110 au total) :**
  - `12` cartes pour chacune des 8 ressources d'étude :
    - `ANNALES` (annales d'examens)
    - `FICHE_SYNTHESE` (fiches de synthèse)
    - `DIAPORAMA` (cours format diaporama)
    - `COURS_PAPIER` (cours format papier / polycopiés)
    - `ENTRAIDE` (sessions de révision entre amis)
    - `FICHE_TD` (fiches d'exercices de TD)
    - `ASSISTANT_IA` (assistance IA)
    - `TUTORAT` (séances de tutorat)
  - `14` cartes Joker **`COUP_DE_GENIE`** (équivalent des `LOCOMOTIVE`s).
- **Zone visible :** `5` cartes Ressource face visible sur le `Plateau`. Si `>= 3` cartes `COUP_DE_GENIE` sont visibles simultanément, les `5` cartes sont défaussées et remplacées automatiquement (`verifierTroisCoupsDeGenie()`).
- **Plateau (`Plateau`) :** Graphe composé de **matières à valider** (`LieuMatiere`, ex. *Maths, Physique, Anglais, AP4B...*) reliées par des **sessions de révision** (`RouteSession`, longueur `1` à `6`, exigeant une `CouleurRessource` donnée ou `LIBRE`). Certaines liaisons sont **en binôme** (`estEnBinome`, équivalent des routes doubles : 1 seule place ouverte à 2–3 joueurs, 2 places à 4–5 joueurs).

---

## 2. Tour de jeu (1 action au choix)
À son tour, l'étudiant courant choisit **une** des 3 actions suivantes :

1. **Piocher des cartes Ressource :**
   - Prendre jusqu'à `2` cartes (dans la pioche cachée ou dans la zone visible).
   - Prendre une carte **`COUP_DE_GENIE`** face visible compte pour `2` cartes (met immédiatement fin au tour).
2. **Valider une Session de révision (`RouteSession`) :**
   - Défausser `L` cartes de la ressource exigée (ou d'un même type quelconque si la session est `LIBRE`) + d'éventuels jokers `COUP_DE_GENIE`.
   - Dépenser `L` heures de concentration (`heuresRestantes`) et marquer les points correspondants :
     - `1 -> 1 pt` | `2 -> 2 pts` | `3 -> 4 pts` | `4 -> 7 pts` | `5 -> 10 pts` | `6 -> 15 pts`
3. **Piocher de nouvelles Fiches d'Examen (`TicketExamen`) :**
   - Piocher `3` fiches d'Examen, en conserver au moins `1`, et remettre les autres sous la pioche.

---

## 3. Fin de partie et Score
- **Déclenchement :** Dès qu'un étudiant atteint **`<= 2` heures de concentration restantes**, le Jour J des partiels arrive (`dernierTourDeclenche = true`) : chaque joueur (y compris celui qui a déclenché la fin) joue **1 dernier tour**.
- **Calcul du score final (`calculerScoresFinaux()`) :**
  - Points des sessions de révision validées (`RouteSession`)
  - `+ valeur` de chaque `TicketExamen` réussi (les deux matières sont reliées par les sessions du joueur)
  - `- valeur` de chaque `TicketExamen` échoué (rattrapage !)
  - `+ 10 pts` de **Bonus « Major de Promo »** pour l'étudiant ayant la plus longue chaîne continue de sessions de révision (tous les ex-æquo marquent les 10 points).
- **Départage en cas d'égalité :** si plusieurs étudiants terminent avec le même score final, celui ayant validé le plus grand nombre de fiches d'Examen l'emporte ; si l'égalité persiste, le détenteur du bonus *Major de Promo* gagne ; dans le cas contraire, la victoire est partagée.
