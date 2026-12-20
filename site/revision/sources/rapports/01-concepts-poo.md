# Chapitre 1 — Concepts de base de la POO (diapositives 4–9)

> **Source** : `POO Java - Introduction & Partie 1.pptx`, diapositives 4 à 9.
> **Statut** : texte extrait intégralement ; figures des diapositives 5, 6, 8 et 9 **non examinées**.
> **Références** : chaque point est suivi de « diapo N ».

## 1.1 Ce que dit la source

- **Diapo 5** : la programmation orientée objet est « une programmation des classes (catégories d'objet) ». Elle est présentée comme une amélioration de la programmation structurée pour une meilleure « réutilisation et extension ». Formule affichée : « UNE CLASSE = {MÉTHODES + ATTRIBUTS} ».
- **Diapo 6** : objectif de B. Stroustrup : ajouter des classes au langage C, c'est-à-dire « greffer » la programmation orientée objet sur un langage procédural.
- **Diapo 7** : la classe améliore la notion de structure en ajoutant la description des méthodes à celle des données. L'objet est une instance de la classe, un « exemplaire typique » de celle-ci.
- **Diapo 8** : quatre notions :
  - **classe** : classification d'objets ayant les mêmes méthodes et données ;
  - **encapsulation** : « passage obligé par les méthodes » pour manipuler les données ;
  - **héritage** : création d'une nouvelle classe à partir d'une classe existante, en ajoutant méthodes et données ;
  - **polymorphisme** : lorsqu'une classe dérivée redéfinit les méthodes héritées de la classe mère.
- **Diapo 9** : l'**instanciation** est l'opération qui crée l'objet de type classe. Fonctions membres publiques citées : **constructeur** (construire), **destructeur** (détruire), **accesseurs** (lire), **modificateurs** (modifier).

## 1.2 Points clés à retenir

- Une **classe** est un type (un moule) ; un **objet** est une valeur de ce type (une instance).
- En Java, une variable d'objet contient une **référence** vers l'objet, pas l'objet lui-même.
- Le constructeur porte le nom de la classe et n'a **pas** de type de retour.
- Accesseur = `getX()` ; modificateur = `setX()`.
- Les quatre notions du support (classe, encapsulation, héritage, polymorphisme) structurent tout le reste du cours.

## 1.3 Corrections et nuances

**Correction (diapo 8) : le polymorphisme n'est pas seulement la redéfinition.**
Le support définit le polymorphisme comme la redéfinition des méthodes héritées. C'est la forme principale en Java (liaison dynamique), mais il en existe d'autres :
1. la **surcharge** de méthodes (*overloading*), résolue à la compilation ;
2. la **redéfinition** (*overriding*), résolue à l'exécution pour les méthodes non statiques ;
3. le **polymorphisme de sous-type** : une variable de type `Animal` peut référencer un `Chien` et appeler la version redéfinie de `crier()`.
La surcharge et la redéfinition sont détaillées aux chapitres 15 et 16.

**Correction (diapo 9) : le « destructeur » n'existe pas en Java.**
Le support cite un destructeur parmi les fonctions membres. Java ne possède pas de destructeur déterministe : le **ramasse-miettes** libère les objets non atteignables. Pour libérer une ressource (fichier, connexion), on utilise `try-with-resources` avec `AutoCloseable`, ou `close()` dans un `finally`. La méthode `finalize()` est dépréciée et ne doit pas être utilisée.

**Nuance (diapo 8) : l'encapsulation ne se réduit pas au masquage.**
L'encapsulation regroupe données et comportement dans une même unité et protège les **invariants** de l'objet. Le masquage (`private`) n'est qu'un moyen ; les accesseurs/modificateurs publics sont l'interface contrôlée.

**Nuance (diapo 7) : « objet = exemplaire typique »** se lit « objet = instance de la classe ». Une classe peut avoir zéro, un ou plusieurs objets.

## 1.4 Diapositives visuelles non examinées

- **Diapo 4** : page de section « Introduction », logos uniquement.
- **Diapo 5** : figure `image6.png` (dictionnaire de données/fonctions) **non transcrite**.
- **Diapo 6** : portraits et illustrations C / C++ **non transcrits**.
- **Diapo 8** : `image10.png` (encapsulation) et `image11.jpeg` (Car / Mercedes / Audi) **non transcrites**.
- **Diapo 9** : `image12.jpeg` **non transcrite**.

Aucune description détaillée de ces figures n'est inventée ici ; elles sont visibles dans le fichier original.

## 1.5 Références

- Source : diapositives 4–9.
- Pour aller plus loin (proposition) : Javadoc de `java.lang.Object`, chapitres 15 et 16 de ce recueil.
