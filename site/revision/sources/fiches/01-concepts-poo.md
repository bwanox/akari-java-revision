# Chapitre 1 — Concepts de base de la POO (diapositives 4–9)

**Diapositives 4–9** · résumé mobile · source détaillée : `akari-java-v2-docs/cours/01-concepts-poo.md`

> **Lecture** : le texte vient des diapositives dépouillées. Les mentions **Correction**, **Nuance** ou **Proposition** signalent un écart ou un ajout par rapport au support ; ils sont regroupés dans la section dédiée. Les images non examinées ne sont pas décrites.

## L'essentiel (synthèse de la source)

- Une **classe** est un type (un moule) ; un **objet** est une valeur de ce type (une instance).
- En Java, une variable d'objet contient une **référence** vers l'objet, pas l'objet lui-même.
- Le constructeur porte le nom de la classe et n'a **pas** de type de retour.
- Accesseur = `getX()` ; modificateur = `setX()`.
- Les quatre notions du support (classe, encapsulation, héritage, polymorphisme) structurent tout le reste du cours.

## Corrections, nuances et ajouts

- **Correction (diapo 8) : le polymorphisme n'est pas seulement la redéfinition.** Le support définit le polymorphisme comme la redéfinition des méthodes héritées. C'est la forme principale en Java (liaison dynamique), mais il en existe d'autres : 1. la **surcharge** de méthodes (*overloading*), résolue à la compilation ; 2. la **redéfinition** (*overriding*), résolue à l'exécution pour les méthodes non statiques ; 3. Suite dans la fiche détaillée.
- **Correction (diapo 9) : le « destructeur » n'existe pas en Java.** Le support cite un destructeur parmi les fonctions membres. Java ne possède pas de destructeur déterministe : le **ramasse-miettes** libère les objets non atteignables. Pour libérer une ressource (fichier, connexion), on utilise `try-with-resources` avec `AutoCloseable`, ou `close()` dans un `finally`. Suite dans la fiche détaillée.
- **Nuance (diapo 8) : l'encapsulation ne se réduit pas au masquage.** L'encapsulation regroupe données et comportement dans une même unité et protège les **invariants** de l'objet. Le masquage (`private`) n'est qu'un moyen ; les accesseurs/modificateurs publics sont l'interface contrôlée.
- **Nuance (diapo 7) : « objet = exemplaire typique »** se lit « objet = instance de la classe ». Une classe peut avoir zéro, un ou plusieurs objets.

## Source et couverture

- **Source** : diapositives 4–9 du PPTX.
- **Non examiné** : 4, 5, 6, 8, 9 (diapositives essentiellement visuelles, contenu non transcrit).
- **Fiche détaillée** : `akari-java-v2-docs/cours/01-concepts-poo.md` ; matrice complète : `akari-java-v2-docs/couverture/MATRICE_COUVERTURE.md`.
- **Fidélité** : résumé du texte extrait ; aucune image n'est décrite ni inventée.
