#set heading(numbering: (..nums) => {
  let n = nums.pos()
  if n.len() == 1 {
    numbering("1.", ..n)
  } else {
    numbering("1.1", ..n)
  }
})

#let nbrg(doc) = {
  set page(
    numbering: "1",
    number-align: center
  )
  doc
}

#let gl = line(length: 100%, stroke: 0.5pt + gray)

#let fgl = {
  v(3pt)
  line(length: 100%, stroke: 1.5pt + gray)
  v(1em)
}

#let mgl = {
  v(2pt)
  line(length: 100%, stroke: 0.75pt + gray)
  v(0.5em)
}

#let mtitle(body) = {
  block(width: 100%, below: 1em)[
    #text(size: 20pt, weight: "bold", body)
  ]
}

#let wallquote(content) = block(
  stroke: (left: 3pt + gray.lighten(50%)),
  fill: luma(240),
  inset: (left: 1em, rest: 0.6em),
  width: 100%,
  radius: (right: 4pt),
  content
)

#let qbg(content) = {
  box(
    fill: luma(240),
    inset: (x: 3pt, y: 0pt),
    outset: (y: 3pt),
    radius: 2pt,
    content
  )
}

#let ubk(content) = {
  block(breakable: false, content)
}

/* syntax helpers */

#show: nbrg

#mtitle[
  Projet AP4B - Les Aventuriers des Partiels
]
#fgl

#scale(130%, reflow: true)[
  #grid(
    columns: (1fr, 1fr),
    inset: 2pt,
    [
      Luck Poyet

      Élie Fabre
    ],[
      #align(right)[
        UTBM — Automne 2026

        Rapport de Conception (v1)
      ]
    ]
  )
]
#pagebreak()

#scale(130%, reflow: true)[
  #outline(
    title: [Table des Matières],
    depth: 2,
    indent: auto
  )
]
#pagebreak()

= Introduction
#mgl

== Contexte du projet
#gl
_À compléter : cadre de l'UE AP4B (Automne 2026, UTBM), objectifs pédagogiques (conception orientée objet, modélisation UML, cœur logique en Java)._

== Présentation du jeu original
#gl
_À compléter : rappel rapide du principe des Aventuriers du Rail (collecte de cartes, prise de routes, validation de tickets de destination)._

= Adaptation Thématique & Règles du Jeu
#mgl

== Thème « Révisions & Examens »
#gl
_À compléter : présentation du thème choisi autour de la vie étudiante et de la semaine des partiels à l'UTBM._

== Correspondance avec les règles de base
#gl
_À compléter : tableau de correspondance entre les entités d'origine (Joueur, 45 Wagons, Lieu, Route, Cartes Wagon, Locomotive, Ticket) et le modèle adapté (`JoueurEtudiant`, 45 heures de concentration, `LieuMatiere`, `RouteSession`, `CarteRessource`, `COUP_DE_GENIE`, `TicketExamen`)._

== Règles adaptées
#gl
_À compléter : configuration initiale, les 3 actions possibles par tour, déclenchement du dernier tour (≤ 2 h) et calcul du score final (bonus « Major de Promo »)._

= Analyse Fonctionnelle
#mgl

== Identification des acteurs
#gl
_À compléter : présentation des rôles `Organisateur` et `Étudiant`, et explication de la distinction entre rôle UML et personne physique._

== Diagramme de cas d'utilisation
#gl
_À compléter : insertion du diagramme de cas d'utilisation et explication des relations `«include»` et `«extend»`._

== Description des cas d'utilisation principaux
#gl
_À compléter : fiches détaillées de UC1 à UC6 (acteurs, préconditions, scénario nominal, extensions)._

= Conception Orientée Objet & Modélisation UML
#mgl

== Évolution du modèle de classes
#gl
_À compléter : passage du modèle initial v1 (règles de base) au modèle thématique v2._

== Diagramme de classes détaillé
#gl
_À compléter : insertion du diagramme de classes détaillé complet et description du rôle de chaque classe et énumération._

== Justifications des choix de conception
#gl
_À compléter : modélisation des 45 heures par un entier plutôt qu'une classe `Wagon`, séparation de `Couleur` en `CouleurRessource` et `CouleurJoueur`, distinction composition / agrégation / association._

== Diagrammes d'états-transitions
#gl
_À compléter : cycles de vie de `Partie`, `CarteRessource` et `RouteSession`._

== Diagrammes de séquence
#gl
_À compléter : scénarios d'initialisation, pioche de ressources, validation d'une session, pioche de fiches d'examen et calcul final des scores._

= Implémentation du Cœur Logique & Validation
#mgl

== Architecture du code Java
#gl
_À compléter : séparation entre le package modèle (`fr.utbm.ap4b.model`) et l'interface console (`JeuConsole`, `Main`)._

== Choix algorithmiques
#gl
_À compléter : validation des `TicketExamen` par BFS, calcul du plus long chemin continu par DFS avec backtracking, règles des sessions en binôme et sécurité anti-boucle sur les 3 `COUP_DE_GENIE`._

== Tests et validation en console
#gl
_À compléter : présentation de `TestCoeurLogique` (5/5 tests validés) et extrait d'exécution en console._

= Perspectives & Conclusion
#mgl

== Travail restant pour le rendu final
#gl
_À compléter : intégration de l'interface graphique (GUI) branchée sur le cœur logique, mise à jour du rapport et vidéo de démonstration pour le 08/01/2027._

== Conclusion
#gl
_À compléter : bilan de la phase de conception et de l'avancement du projet._
