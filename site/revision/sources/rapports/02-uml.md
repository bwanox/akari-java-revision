# Chapitre 2 — Introduction à l'UML (diapositives 10–14)

> **Source** : diapositives 10 à 14.
> **Statut** : texte extrait ; figures des diapositives 11, 12 et 13 **non examinées**.
> **Références** : « diapo N ».

## 2.1 Ce que dit la source

- **Diapo 10 (définition)** : UML (*Unified Modeling Language*) est un langage unifié de modélisation. Il sert à spécifier, construire, visualiser et décrire un système logiciel. Modéliser, c'est décrire visuellement les besoins et les solutions fonctionnelles et techniques. UML repose sur une sémantique précise et une notation graphique ; il est indépendant des méthodes et des langages de programmation, et n'est pas propriétaire.
- **Diapo 11 (langage UML)** : l'alphabet UML est fait de formes géométriques, de symboles et de chaînes de caractères. Les **mots** sont de deux catégories : les **concepts** (rectangles ou symboles nommés) et les **relations** entre concepts (lignes). Une **phrase** combine ces mots selon la grammaire du langage.
- **Diapo 12 (concepts)** : classes, objets, associations, liens, attributs, méthodes.
  - une **classe** définit un type d'objet et ses caractéristiques ;
  - un **attribut** est une donnée connue d'un objet ;
  - une **méthode** est l'implémentation d'une opération pour un objet ;
  - au niveau des instances, la classe devient **objet** et l'association devient **lien**.
- **Diapo 13 (historique)** : Rational Rose, outil d'édition de diagrammes UML, édité par Rational Software, vendu à IBM en 2003 ; il générait aussi du code Java ou C++.
- **Diapo 14 (diagrammes)** : le support annonce **9 types de diagrammes** répartis en vues **statiques** et **dynamiques** :
  - statiques : cas d'utilisation, classes, objets, composants, déploiement ;
  - dynamiques : collaboration, états-transitions, activités, séquence.

## 2.2 Points clés à retenir

- UML est un **langage de notation**, pas une méthode ni un langage de programmation.
- Les deux diagrammes les plus utiles dans ce cours : **cas d'utilisation** (besoins) et **classes** (structure).
- Les diagrammes de **séquence** décrivent les interactions dans le temps.
- Une relation de **généralisation** (héritage) se dessine avec un triangle creux pointant vers la super-classe ; une **réalisation** d'interface avec un triangle creux et des pointillés (proposition de complément, non détaillée dans le support).

## 2.3 Corrections et nuances

**Correction (diapo 14) : UML ne définit plus 9 diagrammes.**
Le chiffre « 9 » correspond à UML 1.x. **UML 2.x** définit **14 types de diagrammes**, répartis en 7 diagrammes de structure et 7 diagrammes de comportement :
- structure : classes, objets, composants, déploiement, packages, structures composites, profils ;
- comportement : cas d'utilisation, activités, états-transitions, séquence, communication (ex-collaboration), temps, interaction globale.

**Correction (diapo 14) : le diagramme de cas d'utilisation n'est pas statique.**
Le support le classe dans les « vues statiques ». En UML 2, c'est un diagramme de **comportement**. Le classement statique/dynamique du support est donc à prendre avec recul.

**Précision (diapo 13) :** le texte du support lui-même parle de **Rational Software** ; « Rational Machines » n'est pas le nom de l'entreprise. Rational Software a été rachetée par IBM en 2003.

**Nuance (diapo 10) :** « UML n'est pas propriétaire » : la notation est un standard ouvert, mais l'acronyme et les documents de spécification sont gérés par l'OMG ; les outils, eux, peuvent être commerciaux.

## 2.4 Diapositives visuelles non examinées

- **Diapo 11** : `image13.png`, `image14.png` (exemples de symboles UML) **non transcrites**.
- **Diapo 12** : `image15.png` (exemple classe/objets/liens) **non transcrite**.
- **Diapo 13** : `image16.png`, `image17.gif`, `image18.png` (historique Rational Rose) **non transcrits**.

## 2.5 Références

- Source : diapositives 10–14.
- TD associés : TD1 Ex.2, TD1 Ex.5 (diagramme de classes), TD1 Ex.7 à Ex.10 (diagrammes de cas d'utilisation, de classes et de séquence), TD2 Ex.3 et Ex.5.
