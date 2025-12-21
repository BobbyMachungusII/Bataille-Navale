# Rapport de Conception – Projet de Bataille Navale en Java
## Projet de Bataille Navale Avancée en Java

---

## 1. Introduction

Ce document présente l’évolution architecturale et fonctionnelle du projet de **Bataille Navale en Java**, initialement conçu comme une implémentation enrichie du jeu classique.

Depuis la première version, le projet a connu une **refonte progressive et structurante**, visant à :

- renforcer la **robustesse du modèle**,
- améliorer la **séparation stricte des responsabilités**,
- faciliter l’**ajout de nouvelles mécaniques de jeu**,
- rendre l’IA plus réaliste et évolutive,
- intégrer une **interface graphique réactive et informative**.

Le diagramme UML actuel reflète une architecture **MVC aboutie**, intégrant plusieurs patrons de conception et respectant les principes **SOLID** de manière plus systématique que dans la version initiale.

---

## 2. Évolutions majeures de l’architecture globale

### 2.1 Clarification et renforcement du pattern MVC

L’architecture suit désormais clairement le modèle **MVC** :

- **Model** : logique métier pure (grille, obstacles, joueurs, outils, IA)
- **View** : interface Swing découpée en panels spécialisés
- **Controller** : orchestration du jeu et médiation entre vue et modèle

Cette séparation est désormais **stricte** :
- la vue n’accède jamais directement aux structures internes du modèle,
- le modèle ne dépend d’aucune classe graphique,
- le contrôleur agit comme point d’entrée unique pour les actions utilisateur.

---

## 3. Le Modèle : raffinements et extensions

### 3.1 Classe Position : fiabilité accrue

La classe `Position` a été enrichie pour devenir un **véritable objet valeur** :

- implémentation de `equals()` et `hashCode()`  
  → utilisation fiable comme clé dans des structures (`Hashtable`, `ArrayList`)
- méthodes `addX()` et `addY()`  
  → utilisées par l’IA pour des déplacements directionnels
- meilleure encapsulation des coordonnées

👉 Cette évolution a permis de **sécuriser toute la logique spatiale**, notamment pour l’IA et la gestion des tirs.

---

### 3.2 La Grille (Grid) : cœur du moteur de jeu

La classe `Grid` est devenue le **pivot central** du jeu.

#### Nouvelles responsabilités clés :
- gestion avancée des îles :
    - `initIsland()`
    - `initIslandProp()` (îles proportionnelles à la taille de la grille)
- ajout dynamique d’outils cachés dans les terrains
- détection fine :
    - `allShipDead()`
    - `shipDead(pos)`
    - `haveAllSubMarinDestroy()`
- conversion explicite des directions (`Direction` enum)

#### Améliorations architecturales :
- usage cohérent de `ObstacleType` pour éviter tout `instanceof`
- notifications centralisées via **Observer**
- découplage total entre logique de jeu et affichage

La grille est désormais **autosuffisante**, testable indépendamment de l’interface graphique.

---

## 4. Obstacles : généralisation et spécialisation propre

### 4.1 Obstacle abstrait

La classe `Obstacle` a été clarifiée :
- elle définit désormais un **contrat unique** via `hit()`
- chaque obstacle est responsable de son comportement lors d’une interaction

👉 Cela renforce le **principe de responsabilité unique**.

---

### 4.2 Navires (Ship) et ShipFactory

Évolutions notables :
- ajout de `isDestroyed()` pour une gestion claire de l’état
- centralisation de la création via `ShipFactory`

Avantages :
- cohérence des caractéristiques des navires
- facilité d’ajout de nouveaux types
- suppression de toute duplication dans le contrôleur

---

### 4.3 Terrains et pièges

- `Earth` peut contenir dynamiquement un `ToolType`
- `Trap` devient une vraie spécialisation d’Obstacle
- `BlackHole` illustre un piège à comportement actif

👉 Le gameplay gagne en **profondeur stratégique**, sans complexifier le reste du code.

---

## 5. Outils : abstraction et retour d’action unifié

Les outils reposent désormais sur :
- `ToolType`
- `TargetType`
- `TargetReturn`

### Apport majeur : `TargetReturn`

Cet objet encapsule :
- le type d’action (tir / recherche),
- la valeur de retour (nombre de touches),
- l’état de destruction d’un navire.

👉 Cela permet :
- une IA plus intelligente,
- un affichage détaillé des résultats,
- une logique uniforme pour tous les outils (Torpedo, Bomb, Sonar).

---

## 6. Les joueurs : responsabilités mieux réparties

### 6.1 Classe Player

La classe abstraite `Player` gère désormais :
- son inventaire d’outils (quantifié),
- sa grille,
- la gestion des observateurs,
- les accès contrôlés aux informations de la grille.

Le joueur devient un **orchestrateur**, pas un décideur.

---

### 6.2 Joueur Humain

Ajouts importants :
- `HumanObserver` pour synchroniser l’UI (outils sélectionnés, quantités)
- gestion graphique du placement des navires
- notifications précises lors des changements d’outil

---

### 6.3 Joueur Ordinateur et IA Strategy

L’IA repose toujours sur le pattern **Strategy**, mais a été fortement améliorée.

#### `RandStrat`
- version simple, robuste, sans état complexe

#### `SmartStrat`
- gestion des positions disponibles
- détection de bateaux
- orientation intelligente (horizontal / vertical)
- fallback automatique pour éviter tout blocage

👉 L’IA est désormais **fiable, déterministe et extensible**.

---

## 7. Le Contrôleur : chef d’orchestre unique

`GameControllerClassic` a gagné en responsabilités mais aussi en clarté :

- initialisation complète du jeu
- gestion des attaques humaines et IA
- liaison entre modèle et vue
- point d’entrée unique pour toutes les actions

Cela permet :
- de changer facilement les règles,
- d’ajouter de nouveaux modes,
- de tester le modèle indépendamment de l’interface.

---

## 8. La Vue : interface modulaire et réactive

L’interface Swing est désormais découpée en panels spécialisés :

- `ConfigPanel` : configuration du jeu
- `ShipPlacementPanel` : placement manuel
- `GamePanel` : conteneur principal
- `GridHumanObserverPanel` / `GridComputerObserverPanel`
- `ToolPanel`
- `PlayerInfoPanel` (statistiques + log)
- `EndPanel`

Chaque panel :
- observe le modèle via `GridObserver` ou `HumanObserver`
- ne contient **aucune logique métier**
- réagit uniquement aux événements

---

## 9. Bonnes pratiques et patterns appliqués

### Patterns :
- Observer
- Strategy
- Factory
- Polymorphisme généralisé

### Principes SOLID réspecter

---

## 10. Conclusion

Cette nouvelle version du projet représente une **évolution significative** par rapport à la conception initiale :

- architecture plus propre et robuste,
- IA réellement exploitable,
- gameplay enrichi,
- interface réactive et informative,
- base solide pour de futures extensions.