# Diagramme de Cas d'Utilisation UML — Séance 1

## 1. Identification des acteurs (rôles)

- **`Organisateur`** : rôle joué au lancement pour paramétrer la partie (nombre de joueurs, noms, couleurs) et la démarrer.
- **`Étudiant`** : rôle joué par chacun des `2` à `5` joueurs pendant la partie (consulter le plateau, piocher, valider une session, consulter les résultats). *La personne qui a joué le rôle d'`Organisateur` joue ensuite aussi le rôle d'`Étudiant`.*


---

## 2. Diagramme de cas d'utilisation

```mermaid
flowchart LR
    Org["👤 Organisateur"]
    Etu["👤 Étudiant"]

    subgraph SYS["Système : Les Aventuriers des Partiels (UTBM)"]
        direction TB
        UC1(["UC1 : Configurer et démarrer la partie"])
        UC1b(["Choisir fiches d'examen initiales (min. 2/4)"])
        UC2(["UC2 : Consulter le plateau, la main et les scores"])
        UC3(["UC3 : Piocher des cartes Ressource"])
        UC3b(["Renouveler les 5 cartes visibles"])
        UC4(["UC4 : Valider une session de révision"])
        UC4a(["Défausser cartes et dépenser des heures"])
        UC4b(["Déclencher le dernier tour"])
        UC5(["UC5 : Piocher des fiches d'Examen"])
        UC5b(["Conserver au moins 1 fiche"])
        UC6(["UC6 : Consulter le classement final"])
        UC6b(["Calculer scores et vérifier les examens"])

        UC1 -.->|"«include»"| UC1b
        UC3b -.->|"«extend» (si ≥ 3 COUP_DE_GENIE)"| UC3
        UC4 -.->|"«include»"| UC4a
        UC4b -.->|"«extend» (si heuresRestantes ≤ 2)"| UC4
        UC5 -.->|"«include»"| UC5b
        UC6 -.->|"«include»"| UC6b
    end

    Org --- UC1
    Etu --- UC2
    Etu --- UC3
    Etu --- UC4
    Etu --- UC5
    Etu --- UC6
```

---

## 3. Rédaction des cas d'utilisation principaux

### UC1 — Configurer et démarrer la partie
- **Acteur :** `Organisateur`.
- **Préconditions :** La partie n'a pas encore démarré.
- **Scénario nominal :**
  1. L'organisateur saisit le nombre de joueurs (`2` à `5`), leurs noms et leurs couleurs (`CouleurJoueur`).
  2. Le système initialise le `Plateau` (matières, sessions, pioches, `5` cartes visibles).
  3. Le système distribue à chaque étudiant `45` heures de concentration, `4` `CarteRessource` et `4` `TicketExamen`.
  4. **`«include»` Choisir fiches d'examen initiales :** chaque étudiant sélectionne au moins `2` `TicketExamen` à conserver.

### UC2 — Consulter le plateau, la main et les scores
- **Acteur :** `Étudiant`.
- **Préconditions :** La partie est en cours.
- **Scénario nominal :** L'étudiant consulte l'état du `Plateau` (`LieuMatiere`, `RouteSession` libres ou occupées, `5` cartes visibles), sa main (uniquement la sienne), ses `TicketExamen`, ses heures restantes et les scores.

### UC3 — Piocher des cartes Ressource
- **Acteur :** `Étudiant`.
- **Préconditions :** La partie est en cours, **c'est le tour de l'étudiant**, et il n'a pas encore effectué d'action ce tour-ci.
- **Scénario nominal :**
  1. L'étudiant pioche `1` carte dans la pioche cachée ou dans la zone visible (`5` cartes).
  2. S'il ne s'agit pas d'un `COUP_DE_GENIE` pris face visible, il pioche une 2e carte (cachée ou visible hors `COUP_DE_GENIE` visible).
  3. Le tour passe à l'étudiant suivant.
- **Extension (`«extend»`) :** Si à la suite d'un remplacement `>= 3` cartes `COUP_DE_GENIE` sont visibles, le système défausse et renouvelle automatiquement les `5` cartes visibles (`verifierTroisCoupsDeGenie()`).

### UC4 — Valider une session de révision
- **Acteur :** `Étudiant`.
- **Préconditions :** La partie est en cours, **c'est le tour de l'étudiant**, la `RouteSession` visée est disponible (`estDisponible()`), l'étudiant possède les `CarteRessource` nécessaires et `heuresRestantes >= longueur`.
- **Scénario nominal :**
  1. L'étudiant choisit une `RouteSession` reliant deux `LieuMatiere`.
  2. **`«include»` Défausser cartes et dépenser des heures :** le système défausse `L` cartes compatibles, retire `L` heures à l'étudiant, marque l'étudiant comme propriétaire de la session et ajoute les points (`1` à `15` pts).
  3. Le tour passe à l'étudiant suivant.
- **Extension (`«extend»`) :** Si après cette action `heuresRestantes <= 2`, le système déclenche le dernier tour (`dernierTourDeclenche = true`).

### UC5 — Piocher des fiches d'Examen
- **Acteur :** `Étudiant`.
- **Préconditions :** La partie est en cours, **c'est le tour de l'étudiant**, et la pioche de `TicketExamen` n'est pas vide.
- **Scénario nominal :**
  1. Le système tire jusqu'à `3` `TicketExamen`.
  2. **`«include»` Conserver au moins 1 fiche :** l'étudiant choisit au moins `1` fiche à garder et remet les autres sous la pioche.
  3. Le tour passe à l'étudiant suivant.

### UC6 — Consulter le classement final
- **Acteur :** `Étudiant`.
- **Préconditions :** Le dernier tour de tous les joueurs est terminé (la partie est finie).
- **Scénario nominal :**
  1. **`«include»` Calculer scores et vérifier les examens :** pour chaque étudiant, le système vérifie chaque `TicketExamen` (`+points` si validé, `-points` sinon) et attribue le bonus « Major de Promo » (`+10` pts).
  2. Le système affiche le classement final et le vainqueur aux étudiants.
