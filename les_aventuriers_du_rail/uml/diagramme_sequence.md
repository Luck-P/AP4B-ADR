# Diagrammes de Séquence UML — Séance 2


---

## 1. Initialisation et démarrage de la partie

```mermaid
sequenceDiagram
    actor Org as Organisateur
    participant P as Partie
    participant Pl as Plateau
    participant J as JoueurEtudiant

    Org->>P: ajouterJoueur(J) [2 à 5 joueurs]
    Org->>P: demarrer()
    P->>Pl: initialiserPlateau()
    Note over Pl: Crée matières, sessions, pioches mélangées et 5 cartes visibles
    Pl->>Pl: verifierTroisCoupsDeGenie()

    loop Pour chaque JoueurEtudiant
        loop 4 fois
            P->>Pl: piocherCarte()
            Pl-->>P: carte
            P->>J: ajouterCarte(carte)
        end
        P->>Pl: tirerTickets(4)
        Pl-->>P: 4 fiches TicketExamen
        P-->>Org: demander choix (min. 2 fiches à garder)
        Org->>P: conserverTickets(J, choisis, rendus)
        P->>J: ajouterTicket(choisis)
        P->>Pl: remettreTicketsSousPioche(rendus)
    end
```

---

## 2. Tour de jeu : Piocher des cartes Ressource

```mermaid
sequenceDiagram
    actor E as Étudiant
    participant P as Partie
    participant Pl as Plateau
    participant J as JoueurEtudiant

    E->>P: choix pioche (1re carte)

    alt Pioche cachée
        P->>Pl: piocherCarte()
        Note over Pl: Si pioche vide → recyclerDefausse()
        Pl-->>P: carte1
        P->>J: ajouterCarte(carte1)
    else Zone visible (index 0..4)
        P->>Pl: piocherCarteVisible(index)
        Pl->>Pl: verifierTroisCoupsDeGenie()
        Pl-->>P: carte1
        P->>J: ajouterCarte(carte1)
    end

    alt carte1 est COUP_DE_GENIE prise face visible
        Note over P: Compte pour 2 cartes → fin immédiate du tour
    else Sinon (pioche d'une 2e carte autorisée)
        E->>P: choix 2e carte (cachée ou visible hors COUP_DE_GENIE)
        P->>Pl: piocherCarte() / piocherCarteVisible(index)
        Pl-->>P: carte2
        P->>J: ajouterCarte(carte2)
    end

    P->>P: tourSuivant()
```

---

## 3. Tour de jeu : Valider une session de révision

```mermaid
sequenceDiagram
    actor E as Étudiant
    participant P as Partie
    participant Pl as Plateau
    participant R as RouteSession
    participant J as JoueurEtudiant

    E->>P: validerSession(J, R, cartesChoisies)
    P->>Pl: estSessionDisponible(R, nbJoueurs)
    Pl-->>P: disponible (boolean)
    P->>J: possedeCartesPourSession(R, cartesChoisies)
    J-->>P: cartesValides (boolean)

    alt disponible && cartesValides && J.getHeuresRestantes() ≥ R.getLongueur()
        P->>J: retirerCartes(cartesChoisies)
        P->>Pl: defausserCartes(cartesChoisies)
        P->>J: depenserHeures(R.getLongueur())
        P->>R: setProprietaire(J)
        P->>R: getPoints()
        R-->>P: points
        P->>J: ajouterPoints(points)
        P->>P: tourSuivant()
        Note over P: Si heuresRestantes ≤ 2 → dernierTourDeclenche = true
        P-->>E: Session validée !
    else Conditions non remplies
        P-->>E: Validation refusée (ressources ou heures insuffisantes)
    end
```

---

## 4. Tour de jeu : Piocher des fiches d'Examen

```mermaid
sequenceDiagram
    actor E as Étudiant
    participant P as Partie
    participant Pl as Plateau
    participant J as JoueurEtudiant

    E->>P: piocherTickets(J)
    P->>Pl: tirerTickets(3)
    Pl-->>P: listeTickets (jusqu'à 3 fiches)
    P-->>E: afficher fiches tirées
    E->>P: conserverTickets(J, choisis, rendus) [min. 1 choisie]
    loop Pour chaque fiche conservée
        P->>J: ajouterTicket(fiche)
    end
    P->>Pl: remettreTicketsSousPioche(rendus)
    P->>P: tourSuivant()
```

---

## 5. Fin de partie et calcul des scores finaux

```mermaid
sequenceDiagram
    participant P as Partie
    participant J as JoueurEtudiant
    participant T as TicketExamen

    Note over P: Tous les joueurs ont joué leur dernier tour
    P->>P: calculerScoresFinaux()

    loop Pour chaque JoueurEtudiant J
        Note over P: Récupère la liste des RouteSession possédées par J
        loop Pour chaque TicketExamen T de J
            P->>T: verifierValidation(sessionsDeJ)
            T-->>P: estRealise (boolean)
            alt estRealise == true
                P->>J: ajouterPoints(+T.getPoints())
            else estRealise == false
                P->>J: ajouterPoints(-T.getPoints())
            end
        end
        P->>P: calculerCheminPlusLong(J)
    end

    Note over P: Attribue +10 pts au(x) détenteur(s) du plus long chemin (Major de Promo)
    P-->>P: Détermine le vainqueur (score le plus élevé)
```
