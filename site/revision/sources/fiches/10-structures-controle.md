# Chapitre 10 — Structures de contrôle (diapositives 99–113)

**Diapositives 99–113** · résumé mobile · source détaillée : `akari-java-v2-docs/cours/10-structures-controle.md`

> **Lecture** : le texte vient des diapositives dépouillées. Les mentions **Correction**, **Nuance** ou **Proposition** signalent un écart ou un ajout par rapport au support ; ils sont regroupés dans la section dédiée. Les images non examinées ne sont pas décrites.

## L'essentiel (synthèse de la source)

- `if` / `else if` / `else` s'évaluent dans l'ordre ; `switch` teste l'égalité.
- Sans `break`, un `case` « tombe » dans le suivant (*fall-through*), parfois volontaire.
- `for` est adapté quand le nombre d'itérations est connu ; `while` quand il dépend d'une condition ; `do-while` garantit au moins une exécution.
- `break` sort de la boucle (ou du `switch`) ; `continue` passe à l'itération suivante.
- Une boucle `for-each` ne permet pas de modifier la structure pendant le parcours (pas de suppression sûre).

## Corrections, nuances et ajouts

- **Correction (diapo 104) : noms des enveloppes et types acceptés.** L'enveloppe de `char` est `Character`, pas `Char`. `switch` accepte `byte`, `short`, `char`, `int` (et leurs enveloppes via l'unboxing), `String` (Java 7+) et `enum` ; il **n'accepte pas** `long`, `float`, `double`, `boolean`. Le support oublie de le préciser.
- **Complément moderne (hors source) :** depuis Java 14, `switch` peut être une **expression** avec la syntaxe flèche : (code : bloc 5) Depuis Java 21, le filtrage de motifs (`case Integer i ->`) est également possible.
- **Nuance (diapo 107) : `for-each`.** La variable de boucle est une **copie** : affecter `variable` ne modifie pas le tableau. Pour modifier les éléments, utiliser un index. Pour supprimer pendant un parcours, utiliser un `Iterator.remove()`.
- **Précision (diapo 108) :** `do-while` s'exécute au moins une fois, même si la condition est fausse dès le départ. Le support écrit `While` avec une majuscule dans la syntaxe ; le mot-clé est `while`.
- **Précision (diapo 101) :** toujours mettre des accolades, même pour une instruction : cela évite le piège du `else` associé au mauvais `if`.
- **Précision (diapo 110/112) :** `break` et `continue` peuvent porter sur une boucle étiquetée (`label: for (...) { ... break label; }`).

## Syntaxe et exemples (blocs de code de la fiche)

### Bloc 1

```java
  if (expression) {
      // statements
  } else {
      // some other code
  }
  
```

### Bloc 2

```java
  switch (variable) {
      case VALUE1:
          // statements
          break;
      case VALUE2:
          // statements
          break;
      default:
          // statements
  }
  
```

### Bloc 3

```java
  for (Init.; test; Maj.) { /* code */ }
  for (type variable : collection) { /* code */ }
  
```

### Bloc 4

```java
  while (testExpression) { /* codes */ }
  do { /* codes */ } while (testExpression);
  
```

### Bloc 5

```java
int jours = switch (mois) {
    case 2 -> 28;
    case 4, 6, 9, 11 -> 30;
    default -> 31;
};
```

## Source et couverture

- **Source** : diapositives 99–113 du PPTX.
- **Non examiné** : 99, 102, 105, 109, 111, 113 (diapositives essentiellement visuelles, contenu non transcrit).
- **Fiche détaillée** : `akari-java-v2-docs/cours/10-structures-controle.md` ; matrice complète : `akari-java-v2-docs/couverture/MATRICE_COUVERTURE.md`.
- **Fidélité** : résumé du texte extrait ; aucune image n'est décrite ni inventée.
