# Diagramme de Classes UML - v2 (Thème Révisions & Examens)

```mermaid
classDiagram
    class Partie {
        -List~JoueurEtudiant~ joueurs
        -Plateau plateau
        -int indexJoueurCourant
        -boolean dernierTourDeclenche
        +demarrer() void
        +tourSuivant() void
        +calculerScoresFinaux() void
    }

    class Plateau {
        -List~LieuMatiere~ lieuxMatieres
        -List~RouteSession~ routesSessions
        -List~CarteRessource~ piocheCartes
        -List~CarteRessource~ defausseCartes
        -List~CarteRessource~ cartesVisibles
        -List~TicketExamen~ piocheTickets
        +initialiserPlateau() void
        +piocherCarte() CarteRessource
        +verifierTroisCoupsDeGenie() void
    }

    class LieuMatiere {
        -String nom
        +getNom() String
    }

    class RouteSession {
        -LieuMatiere depart
        -LieuMatiere arrivee
        -int longueur
        -CouleurRessource couleurRessource
        -JoueurEtudiant proprietaire
        -boolean estEnBinome
        +estDisponible() boolean
        +getPoints() int
    }

    class JoueurEtudiant {
        -String nom
        -CouleurJoueur couleurJoueur
        -int score
        -int heuresRestantes
        -List~CarteRessource~ main
        -List~TicketExamen~ tickets
        +ajouterPoints(int points) void
        +depenserHeures(int nbHeures) void
    }

    class CarteRessource {
        -CouleurRessource couleurRessource
        +estJoker() boolean
    }

    class TicketExamen {
        -LieuMatiere depart
        -LieuMatiere arrivee
        -int points
        -boolean estRealise
        +verifierValidation(List~RouteSession~ sessionsEtudiant) boolean
    }

    class CouleurRessource {
        <<enumeration>>
        ANNALES
        FICHE_SYNTHESE
        DIAPORAMA
        COURS_PAPIER
        ENTRAIDE
        FICHE_TD
        ASSISTANT_IA
        TUTORAT
        LIBRE
        COUP_DE_GENIE
    }

    class CouleurJoueur {
        <<enumeration>>
        BLEU
        ROUGE
        VERT
        JAUNE
        VIOLET
    }

    Partie "1" *-- "2..5" JoueurEtudiant : regroupe
    Partie "1" *-- "1" Plateau : contient
    Plateau "1" *-- "*" LieuMatiere : comporte
    Plateau "1" *-- "*" RouteSession : comporte
    Plateau "1" o-- "*" CarteRessource : stocke
    Plateau "1" o-- "*" TicketExamen : stocke
    RouteSession "*" --> "2" LieuMatiere : relie
    RouteSession "*" --> "0..1" JoueurEtudiant : validee par
    JoueurEtudiant "1" o-- "*" CarteRessource : possede en main
    JoueurEtudiant "1" o-- "*" TicketExamen : doit valider
    TicketExamen "*" --> "2" LieuMatiere : cible
    CarteRessource "*" --> "1" CouleurRessource : a pour type
    RouteSession "*" --> "1" CouleurRessource : exige
    JoueurEtudiant "*" --> "1" CouleurJoueur : est identifie par
```
