# Rapport de Conception – Projet de Bataille Navale en Java
## 1. Introduction

Ce projet propose une version enrichie du jeu classique de bataille navale.
L’objectif principal est de concevoir une architecture modulaire, extensible et facile à maintenir, en permettant notamment :

- l’ajout de nouveaux types d’obstacles (navires, pièges, terrains),
- des outils variés pour les joueurs,
- des comportements d’IA interchangeables,
- des modes de jeu alternatifs.

Le diagramme UML fourni orientait fortement une structure objet, exploitant plusieurs patterns classiques.


## 2. Le Modèle : Structure interne du jeu
 - ### 2.1.Position

La classe Position représente une case de la grille.

Choix de conception :

- Utilisation de coordonnées _x et _y simples et intuitives.
- Méthode statique getRandPos() pour centraliser la génération de positions aléatoires.
- Méthode isSame() pour faciliter les comparaisons.

- ### 2.2. Gestion des obstacles

Tous les éléments placés sur la grille héritent de la classe abstraite Obstacle.
Elle regroupe les propriétés communes :

- dimensions (_length, _width)
- position(s)
- type (ObstacleType).

Raisons de ce choix :

- Favoriser le polymorphisme : navires, pièges, terrains sont traités de manière uniforme.
- Réduire la duplication de code.
- Préparer l’ajout de nouveaux obstacles sans modifier la structure existante.

Types d’obstacles (enum ObstacleType) :

- SHIP
- TRAP
- EARTH
- WATER

Cela simplifie les contrôles de type et évite les instanceof.

## 3. Objets concrets dérivés d’Obstacle
- ### 3.1. Les navires (Ship)

Chaque navire est caractérisé par :

- son type (ShipType)
- sa taille
- ses points de vie (_pv)

Choix de conception :

- Gestion du dommage encapsulée dans hit().
- L'utilisation de ShipType facilite l’ajout ou la modification des caractéristiques de chaque navire.
- Le navire est responsable de son état (principe de responsabilité unique).
- Ajouter de nouveaux types de navires (nucléaire, drone…) est trivial via l’énum.

- ### 3.2. Les terrains (Earth)

La classe Earth représente un terrain qui peut éventuellement cacher un outil.

Choix de conception :

- Couplage faible entre obstacle et outil (composition).
- Interaction intéressante pour le gameplay (bonus découvert après un creusage).

- ### 3.3. Les pièges (Trap)

Les pièges héritent de l’abstraction Trap, elle-même une spécialisation d’Obstacle.

Motivation :

- Prévoir plusieurs pièges aux comportements variés (BlackHole, Tornado, etc.)
- Faciliter l'ajout de nouveaux pièges sans modifier le reste du modèle.

## 4. La Grille (Grid)

La classe Grid est l’élément central de la logique spatiale :

Responsabilités :

- Ajouter un obstacle
- Tester un tir (hit)
- Creuser pour récupérer un outil (dig)
- Garantir que les positions restent valides (fit)
- Informer les observateurs en cas d’action (pattern Observer)

Choix de conception :

- Hashtable<Position,Obstacle> pour associer directement une position à un obstacle
- Liste des positions déjà visées 
- - → évite des tirs répétés, garde la trace des actions

- Pattern Observer (GridObserver)
- - → Séparation des notifications et de la logique métier
- - → Permet par exemple un affichage visuel réactif ou un log

La classe GridIsland illustre une variante (ex : îles, obstacles naturels), démontrant la flexibilité du design.

## 5. Les outils (Tool)

Un outil est un objet utilisable par un joueur pour interagir avec la grille.

**Interface Tool**

Elle définit une seule méthode :
```java
target(grid,pos);
```
→ Le polymorphisme permet d’ajouter des outils sans modifier les joueurs ni la grille.

Outils existants :

- Torpedo
- Bomb
- Sonar

Chacun applique une logique différente (zone, profondeur, détection…).

## 6. Les joueurs (Player)
**Classe abstraite Player**

Centralise :

- sa grille personnelle
- sa liste d’outils
- l’outil actuellement équipé
- la méthode useTool

Choix :

- Inversion de dépendance : le joueur ne manipule que des Tool, jamais des types concrets
- Permet d’ajouter de nouveaux types de joueurs (humains, IA, etc.)

- ### 6.1. Joueur humain

Hérite du comportement de base.

- ### 6.2. Joueur ordinateur (IA)

Le joueur IA contient :
```java
IaStrategy _strategy;
```
→ application du pattern Strategy

Avantages :

- Plug & play : ajouter une nouvelle stratégie devient trivial.
- Séparation totale entre le joueur (exécutant) et la logique de décision (stratégie).

Stratégies actuelles :

- RandStrat : tirs aléatoires
- SmartStrat : tirs optimisés (ex : autour d'un touché)

## 7. Contrôleur du jeu

La classe GameControllerClassic gère :

- l’initialisation des joueurs
- le déroulement d’un tour
- la détection de fin de partie

Séparer le contrôleur du modèle permet :

- d’implémenter plusieurs modes de jeu (Island, etc.)
- de réduire la complexité des classes modèle
- de changer les règles sans toucher aux classes navires, outils, joueurs…

## 8. Extensibilité et bonnes pratiques appliquées
   
Patterns utilisés :

- MVC → découplage présentation / logique
- Strategy → IA interchangeable
- Observer → notifications d’événements
- Polymorphisme généralisé → obstacles, outils, pièges interchangeables

Principes SOLID :

- S (Single Responsibility) : chaque classe a un rôle précis
- O (Open/Closed) : on étend sans modifier (ex : ajouter un outil, un piège)
- L (Liskov) : toutes les sous-classes d’Obstacle respectent son interface
- I (Interface Segregation) : interfaces simples (Tool, IaStrategy)
- D (Dependency Inversion) : le joueur dépend d'outils abstraits, pas de classes concrètes

## 9. Conclusion

La conception du projet vise à :

- garantir une architecture modulaire, propre et maintenable,
- faciliter l’ajout de nouvelles fonctionnalités (pièges, outils, types de navires, modes de jeu…),
- offrir une structure claire permettant de développer facilement une interface utilisateur ou une IA complexe.

Ce design orienté objet permet de faire évoluer le projet vers un jeu complet et extensible tout en conservant une structure solide et lisible.