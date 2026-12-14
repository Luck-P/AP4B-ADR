# Diagrammes d'États-Transitions UML — Séance 2



---

## 1. Cycle de vie d'une `Partie`

```mermaid
stateDiagram-v2
    [*] --> Configuration : lancement application
    Configuration --> ChoixTicketsInitiaux : demarrer() [2..5 joueurs]
    ChoixTicketsInitiaux --> TourEtudiant : tous les joueurs ont gardé ≥ 2 fiches

    state TourEtudiant {
        [*] --> AttenteAction
        AttenteAction --> PiocheCarte2 : 1re carte ≠ COUP_DE_GENIE visible
        AttenteAction --> FinDuTour : COUP_DE_GENIE visible / session validée / tickets gardés
        PiocheCarte2 --> FinDuTour : 2e carte piochée
        FinDuTour --> [*]
    }

    TourEtudiant --> TourEtudiant : tourSuivant() [heuresRestantes > 2]
    TourEtudiant --> DernierTour : tourSuivant() [heuresRestantes ≤ 2]

    DernierTour --> DernierTour : tourSuivant() [reste des joueurs à jouer]
    DernierTour --> CalculScores : dernier joueur a terminé
    CalculScores --> Terminee : calculerScoresFinaux()
    Terminee --> [*]
```

---

## 2. Cycle de vie d'une `CarteRessource`

```mermaid
stateDiagram-v2
    [*] --> DansPioche : initialiserPlateau()
    DansPioche --> ZoneVisible : mise en place (5 cartes)
    DansPioche --> EnMainEtudiant : piocherCarte()
    ZoneVisible --> EnMainEtudiant : piocherCarteVisible()
    ZoneVisible --> DansDefausse : verifierTroisCoupsDeGenie() [≥ 3 COUP_DE_GENIE]
    EnMainEtudiant --> DansDefausse : validerSession() / défausser
    DansDefausse --> DansPioche : recyclerDefausse() [pioche vide]
```

---

## 3. Cycle de vie d'une `RouteSession`

```mermaid
stateDiagram-v2
    [*] --> Disponible : initialiserPlateau()
    Disponible --> Validee : validerSession() [cartes et heures suffisantes]
    Disponible --> Bloquee : voie jumelle prise [partie à 2 ou 3 joueurs]
    Validee --> [*]
    Bloquee --> [*]
```
