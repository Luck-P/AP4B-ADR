# Diagramme de Classes Détaillé UML — Séance 2

Ce diagramme approfondit [diagramme_classes_v2.md](file:///c:/Users/fabre/Desktop/FISE/AP4B/projet/les_aventuriers_du_rail/uml/diagramme_classes_v2.md) en intégrant l'ensemble des méthodes métier identifiées grâce aux diagrammes de séquence et d'états-transitions.

```mermaid
classDiagram
    class Partie {
        -List~JoueurEtudiant~ joueurs
        -Plateau plateau
        -int indexJoueurCourant
        -boolean dernierTourDeclenche
        -int toursRestantsDernierTour
        +ajouterJoueur(JoueurEtudiant j) void
        +demarrer() void
        +piocherCarteCachee(JoueurEtudiant j) CarteRessource
        +piocherCarteVisible(JoueurEtudiant j, int index) CarteRessource
        +validerSession(JoueurEtudiant j, RouteSession s, List~CarteRessource~ cartes) boolean
        +piocherTickets(JoueurEtudiant j) List~TicketExamen~
        +conserverTickets(JoueurEtudiant j, List~TicketExamen~ choisis, List~TicketExamen~ rendus) void
        +tourSuivant() void
        +estTerminee() boolean
        +calculerScoresFinaux() void
        +calculerCheminPlusLong(JoueurEtudiant j) int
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
        +piocherCarteVisible(int index) CarteRessource
        +defausserCartes(List~CarteRessource~ cartes) void
        +recyclerDefausse() void
        +verifierTroisCoupsDeGenie() void
        +tirerTickets(int nb) List~TicketExamen~
        +remettreTicketsSousPioche(List~TicketExamen~ tickets) void
        +estSessionDisponible(RouteSession s, int nbJoueurs) boolean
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
        +ajouterCarte(CarteRessource carte) void
        +retirerCartes(List~CarteRessource~ cartes) void
        +ajouterTicket(TicketExamen ticket) void
        +ajouterPoints(int points) void
        +depenserHeures(int nbHeures) void
        +possedeCartesPourSession(RouteSession s, List~CarteRessource~ cartes) boolean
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
