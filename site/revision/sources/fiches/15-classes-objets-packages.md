# Chapitre 15 — Classes, objets, méthodes, packages et modules (diapositives 166–192)

**Diapositives 166–192** · résumé mobile · source détaillée : `akari-java-v2-docs/cours/15-classes-objets-packages.md`

> **Lecture** : le texte vient des diapositives dépouillées. Les mentions **Correction**, **Nuance** ou **Proposition** signalent un écart ou un ajout par rapport au support ; ils sont regroupés dans la section dédiée. Les images non examinées ne sont pas décrites.

## L'essentiel (synthèse de la source)

- Encapsulation = champs privés + méthodes publiques, mais aussi invariants contrôlés dans les setters.
- Constructeur : pas de type de retour ; `this(...)` pour chaîner les constructeurs ; `super(...)` pour la classe mère.
- Surcharge (même nom, paramètres différents) ≠ redéfinition (même signature, sous-classe).
- `static` appartient à la classe, pas à l'instance.
- En Java, les arguments sont **toujours transmis par valeur** : pour un objet, la valeur transmise est la **référence**.

## Corrections, nuances et ajouts

- **Correction (diapo 182–183) : Java n'a pas de « passage par référence ».** Java est **toujours pas valeur** (*pass-by-value*). Pour un objet, la valeur copiée est la **référence**. Conséquences : - la méthode peut modifier l'**état** de l'objet pointé ; - elle ne peut pas réaffecter la variable de l'appelant à un autre objet. (code : bloc 2) Le vocabulaire « par référence » est un abus de langage fréquent mais faux en Java.
- **Correction (diapo 174/177) : pas de destructeur en Java.** Le ramasse-miettes libère la mémoire ; il n'y a pas de destructeur déterministe. Pour libérer des ressources, utiliser `try-with-resources` et `AutoCloseable.close()`. `finalize()` est déprécié et inutilisable.
- **Correction (diapo 170) : `protected`.** Le support restreint `protected` aux classes filles ; il donne aussi accès aux classes du **même package**.
- **Correction (diapo 184/204) : vocabulaire surcharge / redéfinition.** - **Surcharge** (*overloading*) : même nom, paramètres différents, résolution à la compilation. - **Redéfinition** (*overriding*) : même signature, sous-classe, résolution dynamique. Le mot « surdéfinition » est ambigu : le support l'emploie à la fois pour la surcharge (diapo 184) et pour la redéfinition (diapo 204). Il vaut mieux l'éviter.
- **Précision (diapo 179) : méthodes statiques.** Une méthode statique peut accéder aux membres d'instance **via une référence d'objet** (`obj.champ`), mais pas directement (`champ`). `this` est interdit dans une méthode statique.
- **Nuance (diapo 189) : packages.** Convention : nom de package en miroir d'un domaine (`fr.ensa.kenitra.poo`), tout en minuscules. Le package par défaut est déconseillé pour les classes publiées.
- **Nuance (diapo 191) : modules.** Les modules sont surtout utiles aux bibliothèques et aux gros projets ; un petit projet de cours fonctionne très bien sur le classpath sans `module-info.java`.
- 1 autre(s) point(s) de correction sont détaillés dans la fiche source.

## Syntaxe et exemples (blocs de code de la fiche)

### Bloc 1

```java
  modifier returnType nomMethode(parameters) {
      // corps
  }
  
```

### Bloc 2

```java
void f(int x) { x = 10; }                  // sans effet dehors
void g(int[] t) { t[0] = 10; }             // effet visible
void h(int[] t) { t = new int[]{1}; }      // sans effet dehors
```

## Source et couverture

- **Source** : diapositives 166–192 du PPTX.
- **Non examiné** : 166, 171, 173, 180, 183, 185, 187, 190 (diapositives essentiellement visuelles, contenu non transcrit).
- **Fiche détaillée** : `akari-java-v2-docs/cours/15-classes-objets-packages.md` ; matrice complète : `akari-java-v2-docs/couverture/MATRICE_COUVERTURE.md`.
- **Fidélité** : résumé du texte extrait ; aucune image n'est décrite ni inventée.
