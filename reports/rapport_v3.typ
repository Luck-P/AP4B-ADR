#let primary = rgb("#1B365D")
#let accent = rgb("#2B6CB0")
#let softbg = rgb("#F4F7FA")
#let badgebg = rgb("#EEF2F7")
#let bordercol = rgb("#CBD5E1")
#let textcol = rgb("#1E293B")

#set page(
  paper: "a4",
  margin: (top: 2.2cm, bottom: 2.2cm, left: 2cm, right: 2cm),
)

#set text(
  size: 10.5pt,
  lang: "fr",
  fill: textcol,
)

#set par(
  justify: true,
  leading: 0.65em,
)

#set heading(numbering: (..nums) => {
  let n = nums.pos()
  if n.len() == 1 {
    numbering("1.", ..n)
  } else {
    numbering("1.1", ..n)
  }
})

#show heading.where(level: 1): set text(size: 15pt, weight: "bold", fill: primary)
#show heading.where(level: 1): it => block(
  breakable: false,
  width: 100%,
  above: 1.5em,
  below: 0.8em,
)[
  #set block(above: 0pt, below: 4pt)
  #it
  #line(length: 100%, stroke: 1.4pt + primary)
]

#show heading.where(level: 2): set text(size: 12pt, weight: "bold", fill: accent)
#show heading.where(level: 2): it => block(
  breakable: false,
  width: 100%,
  above: 1.2em,
  below: 0.5em,
)[
  #set block(above: 0pt, below: 3pt)
  #it
  #line(length: 100%, stroke: 0.5pt + bordercol)
]

#show figure.caption: set text(size: 9pt, style: "italic", fill: luma(90))
#show raw.where(block: true): block.with(
  fill: rgb("#F8FAFC"),
  stroke: 0.6pt + bordercol,
  inset: 10pt,
  radius: 4pt,
  width: 100%,
)

#show table.cell.where(y: 0): set text(fill: white, weight: "bold", size: 9.5pt)

#let styled-table(columns: auto, ..args) = table(
  columns: columns,
  stroke: 0.5pt + bordercol,
  inset: 7pt,
  fill: (_, y) => if y == 0 { primary } else if calc.odd(y) { softbg } else { white },
  ..args,
)

#let callout(titre, body) = block(
  breakable: false,
  width: 100%,
  fill: softbg,
  stroke: (left: 3.5pt + primary, rest: 0.5pt + bordercol),
  inset: (left: 1em, right: 0.9em, top: 0.7em, bottom: 0.7em),
  radius: (right: 4pt),
)[
  #text(weight: "bold", fill: primary)[#titre]\
  #v(0.25em)
  #body
]

#let qbg(content) = box(
  fill: badgebg,
  inset: (x: 3.5pt, y: 0pt),
  outset: (y: 2.5pt),
  radius: 2.5pt,
  text(size: 9.5pt, fill: primary)[#content],
)

#let framed-img(path, width: auto, height: auto) = box(
  stroke: 0.6pt + bordercol,
  fill: white,
  inset: 6pt,
  radius: 4pt,
)[
  #image(path, width: width, height: height, fit: "contain")
]

#rect(width: 100%, height: 5pt, fill: primary, radius: 2pt)
#v(2.5em)

#text(size: 10pt, weight: "bold", fill: accent, tracking: 1.2pt)[
  UNIVERSITÉ DE TECHNOLOGIE DE BELFORT-MONTBÉLIARD
]
#v(0.3em)
#text(size: 11pt, fill: luma(90))[
  UE AP4B — Programmation Orientée Objet en Java (Automne 2026)
]

#v(3em)

#block(
  width: 100%,
  fill: softbg,
  stroke: (left: 5pt + primary),
  inset: (x: 1.4em, y: 1.6em),
  radius: (right: 6pt),
)[
  #text(size: 25pt, weight: "bold", fill: primary)[
    Les Aventuriers des Partiels
  ]\
  #v(0.4em)
  #text(size: 13pt, style: "italic", fill: accent)[
    Adaptation thématique des « Aventuriers du Rail » — Édition Vie Étudiante UTBM
  ]
  #v(0.8em)
  #line(length: 45%, stroke: 1.5pt + accent)
  #v(0.6em)
  #text(size: 12pt, weight: "bold", fill: textcol)[
    Rapport de Conception Orientée Objet & Modélisation UML
  ]
]

#v(3em)

#grid(
  columns: (1fr, 1fr),
  gutter: 16pt,
  [
    #block(
      width: 100%,
      stroke: 0.6pt + bordercol,
      inset: 12pt,
      radius: 4pt,
    )[
      #text(size: 9pt, weight: "bold", fill: accent)[RÉALISÉ PAR]\
      #v(0.4em)
      *Luck Poyet* #h(1fr) *Groupe* $10$\
      *Élie Fabre*
    ]
  ],
  [
    #block(
      width: 100%,
      stroke: 0.6pt + bordercol,
      inset: 12pt,
      radius: 4pt,
    )[
      #text(size: 9pt, weight: "bold", fill: accent)[ENCADREMENT & ÉVALUATION]\
      #v(0.4em)
      Fatima-Zahrae El-Qoraychy\
      Franck Gechter
    ]
  ],
)

#v(1fr)

#callout("Résumé du livrable")[
  Ce document présente l'analyse fonctionnelle, l'adaptation thématique autour de la semaine de révisions à l'UTBM, l'ensemble des diagrammes UML (cas d'utilisation, classes, états-transitions, séquence) ainsi que l'implémentation et la validation en console du cœur logique Java.
]

#v(1.2em)
#align(center)[
  #text(size: 9.5pt, fill: luma(110))[
    Jalon 1 — Rendu de conception | Décembre 2026
  ]
]

#pagebreak()

#set page(
  header: align(right)[
    #text(size: 8.5pt, fill: luma(120), style: "italic")[
      Projet AP4B — Les Aventuriers des Partiels (UTBM)
    ]
    #v(-6pt)
    #line(length: 100%, stroke: 0.4pt + bordercol)
  ],
  footer: context align(center)[
    #line(length: 100%, stroke: 0.4pt + bordercol)
    #v(-4pt)
    #text(size: 8.5pt, fill: luma(110))[
      Page #counter(page).display("1 / 1", both: true)
    ]
  ],
)

#show outline.entry.where(level: 1): it => {
  v(0.45em)
  strong(it)
}

#outline(
  title: text(size: 16pt, weight: "bold", fill: primary)[Table des Matières],
  depth: 2,
  indent: auto,
)

#v(1.5em)

#outline(
  title: text(size: 13pt, weight: "bold", fill: accent)[Liste des Figures],
  target: figure.where(kind: image),
)

#pagebreak()

= Introduction

== Contexte du projet
#h(1em) Ce projet s'inscrit dans le cadre de l'unité d'enseignement *AP4B* (Programmation Orientée Objet en Java, Automne 2026 à l'UTBM). L'objectif est de concevoir et d'implémenter une application ludique inspirée d'un jeu de société existant tout en l'adaptant à l'univers universitaire de l'UTBM.

#h(1em) Plutôt que de privilégier un rendu commercial complexe, l'accent est mis sur la *conception UML* (cas d'utilisation, diagrammes de classes, d'états-transitions et de séquence), la propreté de l'architecture orientée objet et la fiabilité du cœur logique en Java, strictement découplé de la future interface graphique.

== Présentation du jeu original
#h(1em) Le jeu retenu pour l'ensemble de la promotion est *Les Aventuriers du Rail*. Dans sa version classique, de $2$ à $5$ joueurs collectent des cartes Wagon colorées afin de prendre possession de liaisons ferroviaires reliant différentes villes sur une carte. Chaque joueur cherche également à relier les paires de villes imposées par ses tickets de destination secrets avant que les réserves de wagons ne s'épuisent.

= Adaptation Thématique & Règles du Jeu

== Thème « Révisions & Examens »
#h(1em) Pour notre adaptation intitulée *Les Aventuriers des Partiels — Édition UTBM*, nous avons choisi de transposer le jeu dans le quotidien des étudiants pendant la semaine décisive des révisions avant les examens finaux.

#h(1em) Le plateau ne représente plus un réseau géographique de villes, mais un *graphe de $12$ matières à valider* (Maths, Physique, Anglais, AP4B, Algorithmique, Bases de Données, Réseaux, Système, Électronique, Mécanique, Management et Projet). Pour réussir leurs examens, les étudiants mobilisent leurs heures de concentration et combinent différentes ressources d'étude.

== Correspondance avec les règles de base
#h(1em) Afin de conserver intégralement l'équilibre et l'esprit du jeu original tout en rendant le code Java immédiatement lisible, chaque entité métier conserve dans son nom de classe la référence au concept d'origine :

#v(0.4em)
#align(center)[
  #styled-table(
    columns: (1.1fr, 1.3fr, 1.2fr),
    [*Jeu original*], [*Adaptation UTBM*], [*Classe / Symbole Java*],
    [Joueur ($2$ à $5$)], [Étudiant], [#qbg[`JoueurEtudiant`] + #qbg[`CouleurJoueur`]],
    [$45$ Wagons], [$20$ Heures de concentration (format compact)], [#qbg[`heuresRestantes`]],
    [Lieu / Ville], [Matière à valider ($12$ matières)], [#qbg[`LieuMatiere`]],
    [Route (longueur $1$ à $6$)], [Session de révision ($23$ liaisons)], [#qbg[`RouteSession`]],
    [Route double], [Session en binôme ($3$ paires)], [#qbg[`estEnBinome`]],
    [8 Cartes Wagon], [8 Ressources d'étude], [#qbg[`CarteRessource`] / #qbg[`CouleurRessource`]],
    [Route Grise], [Révision libre], [#qbg[`LIBRE`]],
    [Locomotive (Joker)], [Coup de génie ($14$ cartes)], [#qbg[`COUP_DE_GENIE`]],
    [Ticket de destination], [Fiche d'Examen ($25$ fiches)], [#qbg[`TicketExamen`]],
    [Chemin le plus long], [Bonus « Major de Promo » ($+10$ pts)], [#qbg[`calculerCheminPlusLong()`]],
  )
]

#v(0.5em)
#h(1em) Les $8$ ressources d'étude ($12$ cartes chacune, soit $96$ cartes auxquelles s'ajoutent $14$ jokers #qbg[`COUP_DE_GENIE`] pour un total de $110$ cartes) sont : #qbg[`ANNALES`], #qbg[`FICHE_SYNTHESE`], #qbg[`DIAPORAMA`], #qbg[`COURS_PAPIER`], #qbg[`ENTRAIDE`], #qbg[`FICHE_TD`], #qbg[`ASSISTANT_IA`] et #qbg[`TUTORAT`].

== Règles adaptées
#h(1em) Le déroulement d'une partie suit fidèlement la structure en trois phases :

+ *État initial :* chaque étudiant démarre avec $0$ point, $20$ heures de concentration, $4$ cartes Ressource et $4$ fiches d'Examen tirées au sort parmi une pioche de $25$ fiches (dont au moins $2$ doivent être conservées). Le plateau expose $5$ cartes Ressource face visible ; si au moins $3$ cartes #qbg[`COUP_DE_GENIE`] apparaissent simultanément dans cette zone, les $5$ cartes sont défaussées et renouvelées.
+ *Tour de jeu ($1$ action au choix) :*
  - *Piocher des cartes Ressource :* prendre jusqu'à $2$ cartes (pioche cachée ou zone visible). Prendre un #qbg[`COUP_DE_GENIE`] face visible compte pour $2$ cartes et met immédiatement fin au tour.
  - *Valider une session de révision :* défausser $L$ cartes compatibles avec la ressource exigée (ou d'un même type quelconque si la session est #qbg[`LIBRE`]), dépenser $L$ heures de concentration et marquer les points selon le barème officiel ($1 -> 1$, $2 -> 2$, $3 -> 4$, $4 -> 7$, $5 -> 10$, $6 -> 15$ points). Pour les sessions en binôme, les deux voies ne sont accessibles qu'à $4$ ou $5$ joueurs (et par deux étudiants différents).
  - *Piocher des fiches d'Examen :* tirer jusqu'à $3$ fiches, en conserver au moins $1$ et remettre les autres sous la pioche.
+ *Fin de partie et score :* dès qu'un étudiant atteint $2$ heures restantes ou moins, chaque joueur (y compris lui-même) joue un dernier tour. Le score final additionne les points des sessions validées, ajoute la valeur des fiches d'Examen réussies, retranche celle des fiches échouées (rattrapage), et accorde $+10$ points au(x) détenteur(s) du plus long enchaînement continu (*Major de Promo* — en cas d'égalité sur cette longueur, tous les étudiants concernés reçoivent le bonus).

#h(1em) *Départage en cas d'égalité :* conformément aux règles officielles, si plusieurs étudiants terminent avec le même score final, la victoire est attribuée selon l'ordre de priorité suivant :
+ l'étudiant ayant validé le *plus grand nombre de fiches d'Examen* ;
+ si l'égalité persiste, celui détenant le bonus *Major de Promo* (plus long enchaînement continu) ;
+ à défaut, les étudiants ex-æquo *partagent la victoire*.

#v(0.4em)
#callout("Calibration du plateau compact")[
  Sur un plateau resserré de $12$ matières et $23$ liaisons ($71$ tronçons au total, dont $64$ accessibles à $2$ ou $3$ joueurs), conserver les $45$ wagons d'origine rendrait le seuil de fin de partie inatteignable. La réserve est donc calibrée à *$20$ heures de concentration* — à l'image des éditions compactes du jeu original — afin d'éviter tout blocage et d'offrir des parties dynamiques adaptées à la démonstration. De même, la pioche de *$25$ fiches d'Examen* (paires de matières non adjacentes calibrées sur leurs plus courts chemins) garantit la distribution initiale de $4$ fiches par participant jusqu'à $5$ joueurs tout en préservant des pioches en cours de partie.
]

= Analyse Fonctionnelle

== Identification des acteurs
#h(1em) En UML, un acteur modélise un *rôle* tenu face au système et non une personne physique ou une classe Java. Une même personne peut donc endosser plusieurs rôles successivement, sans lien d'héritage entre acteurs :

- *Organisateur :* rôle joué au lancement pour configurer le nombre d'étudiants ($2$ à $5$), saisir leurs noms, attribuer leurs couleurs et démarrer la partie.
- *Étudiant :* rôle joué par chacun des participants pendant la partie pour consulter le plateau, piocher des ressources, valider une session de révision, piocher de nouvelles fiches d'examen et consulter le classement final.

== Diagramme de cas d'utilisation
#h(1em) Le diagramme de cas d'utilisation synthétise les fonctionnalités accessibles à chaque rôle ainsi que les dépendances obligatoires (#qbg[`«include»`]) et conditionnelles (#qbg[`«extend»`]). Il ne décrit pas l'ordre chronologique des tours : les contraintes temporelles (*« uniquement pendant son tour »*, *« partie terminée »*) relèvent des préconditions et des diagrammes dynamiques.

#figure(
  framed-img("assets/diag_cas_utilisation.png", width: 80%),
  caption: [Diagramme de cas d'utilisation — Les Aventuriers des Partiels.]
)

== Description des cas d'utilisation principaux
#v(0.3em)
#align(center)[
  #styled-table(
    columns: (0.45fr, 1.3fr, 1.3fr, 1.55fr),
    [*ID*], [*Cas d'utilisation*], [*Acteur & Précondition*], [*Relations UML*],
    [UC1], [Configurer et démarrer la partie], [Organisateur — partie non démarrée], [#qbg[`«include»`] Choisir fiches initiales (min. $2$ sur $4$)],
    [UC2], [Consulter le plateau, la main et les scores], [Étudiant — partie en cours], [---],
    [UC3], [Piocher des cartes Ressource], [Étudiant — tour du joueur], [#qbg[`«extend»`] Renouveler 5 cartes visibles (si $gt.eq 3$ jokers)],
    [UC4], [Valider une session de révision], [Étudiant — tour du joueur, session libre, cartes & heures suffisantes], [#qbg[`«include»`] Défausser cartes et dépenser heures\ #qbg[`«extend»`] Déclencher dernier tour (si $lt.eq 2$ h)],
    [UC5], [Piocher des fiches d'Examen], [Étudiant — tour du joueur, pioche non vide], [#qbg[`«include»`] Conserver au moins $1$ fiche],
    [UC6], [Consulter le classement final], [Étudiant — dernier tour achevé], [#qbg[`«include»`] Calculer scores et vérifier examens],
  )
]

= Conception Orientée Objet & Modélisation UML

== Évolution du modèle de classes
#h(1em) La modélisation statique a suivi une progression itérative en trois étapes :
+ *Version 1 (modèle générique) :* modélisation des $8$ entités de base (#qbg[`Partie`], #qbg[`Plateau`], #qbg[`Lieu`], #qbg[`Route`], #qbg[`Joueur`], #qbg[`Carte`], #qbg[`Ticket`], #qbg[`Couleur`]) issues des règles officielles.
+ *Version 2 (adaptation thématique) :* renommage des classes en conservant le terme d'origine (#qbg[`JoueurEtudiant`], #qbg[`LieuMatiere`], #qbg[`RouteSession`], #qbg[`CarteRessource`], #qbg[`TicketExamen`]) et scission de #qbg[`Couleur`] en deux énumérations distinctes (#qbg[`CouleurRessource`] et #qbg[`CouleurJoueur`]).
+ *Version détaillée (Séance 2) :* ajout des attributs et méthodes métier identifiés lors de la rédaction des diagrammes de séquence (#qbg[`recyclerDefausse()`], #qbg[`estSessionDisponible()`], #qbg[`calculerCheminPlusLong()`], etc.).

== Diagramme de classes détaillé
#h(1em) Le système s'articule autour de $7$ classes et $2$ énumérations dans le package #qbg[`fr.utbm.ap4b.model`] :
- #qbg[`Partie`] : chef d'orchestre gérant la liste des $2$ à $5$ joueurs, l'index du joueur courant, le déclenchement du dernier tour et le calcul des scores finaux.
- #qbg[`Plateau`] : conteneur du graphe ($12$ #qbg[`LieuMatiere`], $23$ #qbg[`RouteSession`]) et des piles (#qbg[`piocheCartes`], #qbg[`defausseCartes`], #qbg[`cartesVisibles`], #qbg[`piocheTickets`]).
- #qbg[`JoueurEtudiant`] : encapsule l'état d'un participant (nom, couleur, score, #qbg[`heuresRestantes`], main de cartes et tickets).
- #qbg[`RouteSession`] : modélise une liaison entre deux #qbg[`LieuMatiere`], sa longueur ($1$ à $6$), sa ressource requise, son statut #qbg[`estEnBinome`] et son éventuel propriétaire.
- #qbg[`CarteRessource`] et #qbg[`TicketExamen`] : représentent respectivement les cartes d'étude et les objectifs secrets reliant deux matières.

#figure(
  framed-img("assets/diag_classes_detaille.png", height: 74%),
  caption: [Diagramme de classes détaillé du cœur logique.]
)

== Justifications des choix de conception
#h(1em) Plusieurs décisions structurelles ont été prises afin de garantir la cohérence du modèle :

+ *Absence de classe Wagon / Heure :* les $20$ heures de réserve d'un joueur sont strictement fongibles et ne portent ni état individuel ni comportement propre. L'occupation d'une liaison sur le plateau étant déjà mémorisée par #qbg[`RouteSession.proprietaire`] et #qbg[`longueur`], un simple entier #qbg[`int heuresRestantes`] dans #qbg[`JoueurEtudiant`] évite l'instanciation inutile de jusqu'à $100$ objets vides.
+ *Séparation de Couleur en deux énumérations :* dans le modèle v1, #qbg[`Couleur`] servait à la fois aux cartes et à l'identité des joueurs. Avec l'adaptation thématique, les cartes représentent des ressources d'étude (#qbg[`CouleurRessource`]) tandis que les joueurs conservent une couleur visuelle (#qbg[`CouleurJoueur`]).
#block(breakable: false)[
3. *Qualification précise des relations UML :*
  - *Composition (#qbg[`*--`]) :* #qbg[`Partie`] possède #qbg[`Plateau`] et regroupe ses #qbg[`JoueurEtudiant`] ; #qbg[`Plateau`] contient les #qbg[`LieuMatiere`] et #qbg[`RouteSession`] formant la carte fixe.
  - *Agrégation (#qbg[`o--`]) :* les #qbg[`CarteRessource`] et #qbg[`TicketExamen`] circulent entre #qbg[`Plateau`] (pioche, zone visible, défausse) et #qbg[`JoueurEtudiant`] (main, objectifs) sans dépendance de cycle de vie exclusif.
  - *Association simple (#qbg[`-->`]) :* #qbg[`RouteSession`] référence $2$ #qbg[`LieuMatiere`] et $0..1$ #qbg[`JoueurEtudiant`] propriétaire sans notion de conteneur.
]
== Diagrammes d'états-transitions
#h(1em) Trois diagrammes d'états-transitions encadrent les changements d'état critiques et préviennent les transitions illégales :
- *Cycle de vie de Partie :* enchaînement #qbg[`Configuration`] $->$ #qbg[`ChoixTicketsInitiaux`] $->$ #qbg[`TourEtudiant`] (avec gestion de la 1re et 2e pioche) $->$ #qbg[`DernierTour`] (à $lt.eq 2$ heures) $->$ #qbg[`CalculScores`] $->$ #qbg[`Terminee`].
- *Cycle de vie de CarteRessource :* passage entre #qbg[`DansPioche`], #qbg[`ZoneVisible`], #qbg[`EnMainEtudiant`] et #qbg[`DansDefausse`], incluant le recyclage de la défausse lorsque la pioche est épuisée.
- *Cycle de vie de RouteSession :* passage de #qbg[`Disponible`] à #qbg[`Validee`] (ou #qbg[`Bloquee`] pour la voie parallèle d'une session en binôme en partie à $2$ ou $3$ joueurs).

#figure(
  framed-img("assets/diag_etat_partie.png", height: 64%),
  caption: [Diagramme d'états-transitions de #qbg[`Partie`].]
)

#grid(
  columns: (1.25fr, 1fr),
  gutter: 12pt,
  [
    #figure(
      framed-img("assets/diag_etat_carte.png", width: 100%),
      caption: [Cycle de vie de #qbg[`CarteRessource`].]
    )
  ],
  [
    #figure(
      framed-img("assets/diag_etat_session.png", width: 100%),
      caption: [Cycle de vie de #qbg[`RouteSession`].]
    )
  ]
)

== Diagrammes de séquence
#h(1em) Cinq diagrammes de séquence formalisent les appels de méthodes entre objets pour l'ensemble des cas d'utilisation : initialisation, pioche de cartes (avec gestion du joker #qbg[`COUP_DE_GENIE`] visible et du contrôle des $3$ jokers), validation d'une session, pioche de fiches d'examen et calcul final des scores.

#figure(
  framed-img("assets/diag_seq_init.png", height: 37%),
  caption: [Séquence 1 — Initialisation et démarrage de la partie.]
)

#figure(
  framed-img("assets/diag_seq_pioche_cartes.png", height: 37%),
  caption: [Séquence 2 — Tour de jeu : piocher des cartes Ressource.]
)

#figure(
  framed-img("assets/diag_seq_valider_session.png", height: 37%),
  caption: [Séquence 3 — Tour de jeu : valider une session de révision.]
)

#figure(
  framed-img("assets/diag_seq_pioche_tickets.png", height: 30%),
  caption: [Séquence 4 — Tour de jeu : piocher des fiches d'Examen.]
)

#figure(
  framed-img("assets/diag_seq_fin.png", height: 38%),
  caption: [Séquence 5 — Fin de partie et calcul des scores finaux.]
)

= Implémentation du Cœur Logique & Validation

== Architecture du code Java
#h(1em) Le projet est développé en Java (JDK 21) et repose sur une séparation nette entre le *modèle métier* et l'*interface utilisateur* :
- #qbg[`fr.utbm.ap4b.model`] ($9$ fichiers) : contient l'intégralité de la logique de jeu sans aucune dépendance à la console (#qbg[`System.in`] / #qbg[`System.out`]) ni à une bibliothèque graphique.
- #qbg[`fr.utbm.ap4b`] ($3$ fichiers) : regroupe #qbg[`Main`] (point d'entrée), #qbg[`JeuConsole`] (boucle interactive en ligne de commande pour tester une partie complète) et #qbg[`TestCoeurLogique`] (batterie de tests automatisés).

#v(0.4em)
#callout("Découplage Modèle / Vue")[
  Cette architecture modulaire permettra, lors de la phase finale, de connecter directement une interface graphique (Swing ou JavaFX) sur #qbg[`Partie`] et #qbg[`Plateau`] sans réécrire les règles du jeu.
]

== Choix algorithmiques
#h(1em) Quatre mécanismes algorithmiques assurent le respect strict des règles :

+ *Validation des fiches d'Examen par BFS (#qbg[`TicketExamen.verifierValidation`]) :* à partir de la matière de départ, un parcours en largeur (#qbg[`ArrayDeque`]) explore uniquement le sous-graphe formé par les #qbg[`RouteSession`] appartenant à l'étudiant jusqu'à atteindre la matière d'arrivée (ou épuiser les sommets accessibles).
+ *Plus long chemin continu par DFS avec backtracking (#qbg[`Partie.calculerCheminPlusLong`]) :* pour déterminer le bonus *Major de Promo* ($+10$ points), un parcours en profondeur teste toutes les chaînes simples d'arêtes possédées par un joueur sans jamais emprunter deux fois la même #qbg[`RouteSession`], en conservant la somme maximale des longueurs.
+ *Contrôle des sessions en binôme (#qbg[`Plateau.estSessionDisponible`]) :* vérifie si une session parallèle relie les mêmes deux matières via #qbg[`relieMemesMatieres()`] ; si oui et qu'elle est déjà prise, la seconde voie est bloquée pour $2$ ou $3$ joueurs, et interdite au même propriétaire pour $4$ ou $5$ joueurs.
+ *Protection anti-boucle sur les $3$ jokers visibles (#qbg[`Plateau.verifierTroisCoupsDeGenie`]) :* avant de défausser et renouveler les $5$ cartes visibles, la méthode vérifie qu'il reste au moins $3$ cartes non-jokers dans le jeu afin d'éviter une boucle infinie en toute fin de partie.

== Tests et validation en console
#h(1em) Le cœur logique a été compilé, packagé en exécutable (#qbg[`aventuriers_des_partiels.jar`]) et validé via $5$ tests unitaires et d'intégration dans #qbg[`TestCoeurLogique`] :

#v(0.3em)
#align(center)[
  #styled-table(
    columns: (1.4fr, 2fr, 0.6fr),
    [*Test exécuté*], [*Comportement vérifié*], [*Statut*],
    [#qbg[`testInitialisationEtDistribution`]], [$12$ matières, $25$ fiches, $5$ cartes visibles, $4$ cartes et $20$ h/joueur, $110$ cartes totales], [Validé],
    [#qbg[`testRegleTroisCoupsDeGenie`]], [Renouvellement et défausse des $5$ cartes si $gt.eq 3$ jokers visibles], [Validé],
    [#qbg[`testValidationSessionEtBinome`]], [Paiement avec jokers, blocage voie jumelle à $2$ joueurs, ouverture à $4$ joueurs], [Validé],
    [#qbg[`testGestionToursEtDernierTour`]], [Déclenchement à $lt.eq 2$ h et exactement $1$ dernier tour par étudiant], [Validé],
    [#qbg[`testCalculScoresEtMajorDePromo`]], [Tickets réussis ($+8$), échoués ($-6$) et bonus $+10$ pts au plus long chemin], [Validé],
  )
]

#v(0.5em)
Extrait de la sortie console obtenue avec #qbg[`java -jar aventuriers_des_partiels.jar --test`] :
```text
=== Projet AP4B : Les Aventuriers des Partiels - Edition UTBM ===
=== Exécution des tests du cœur logique (Séance 2) ===
[OK] testInitialisationEtDistribution
[OK] testRegleTroisCoupsDeGenie
[OK] testValidationSessionEtBinome
[OK] testGestionToursEtDernierTour
[OK] testCalculScoresEtMajorDePromo
=== TOUS LES TESTS SONT PASSÉS AVEC SUCCÈS (5/5) ===
```

= Perspectives & Conclusion

== Travail restant pour le rendu final
#h(1em) En vue du rendu final fixé au *08/01/2027*, les prochaines étapes consistent à :
+ Concevoir et intégrer l'*interface graphique (GUI)* permettant la visualisation interactive du plateau des $12$ matières, la sélection visuelle des cartes Ressource et la validation directe des sessions de révision.
+ Réaliser des tests de parties complètes via l'interface graphique.
+ Mettre à jour le présent rapport de conception avec l'architecture de la couche graphique et enregistrer la vidéo de démonstration d'environ $5$ minutes.

== Répartition du travail & organisation du binôme
#h(1em) Bien que l'architecture globale, les revues de code et la rédaction du rapport soient menées conjointement, les principaux pôles de conception et d'implémentation sont répartis de la manière suivante:

#v(0.3em)
#align(center)[
  #styled-table(
    columns: (0.8fr, 2.6fr),
    [*Membre*], [*Domaines principaux*],
    [*Luck Poyet*], [Analyse fonctionnelle (acteurs et cas d'utilisation), calibration des règles ($20$ h, $25$ fiches, départage), modélisation dynamique (états-transitions et séquence), orchestration (#qbg[`Partie`], #qbg[`JoueurEtudiant`], #qbg[`TicketExamen`]), algorithmes BFS/DFS et tests console (#qbg[`JeuConsole`], #qbg[`TestCoeurLogique`]).],
    [*Élie Fabre*], [Modélisation statique (diagramme de classes et relations UML), architecture des packages, entités du graphe et des ressources (#qbg[`Plateau`], #qbg[`LieuMatiere`], #qbg[`RouteSession`], #qbg[`CarteRessource`], énumérations), règles des sessions en binôme et gestion des pioches / $3$ jokers.],
  )
]

== Conclusion
#h(1em) Au terme de cette phase de conception, l'ensemble des règles adaptées au thème *Révisions & Examens* a été formalisé à travers des diagrammes UML cohérents (cas d'utilisation, classes détaillé, états-transitions et séquence). Le cœur fonctionnel Java est complet, modulaire et validé par des tests automatisés en console, offrant une base solide pour aborder le développement de l'interface graphique.
