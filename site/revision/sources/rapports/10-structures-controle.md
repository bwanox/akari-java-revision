# Chapitre 10 — Structures de contrôle (diapositives 99–113)

> **Source** : diapositives 99 à 113.
> **Statut** : texte extrait ; exemples des diapositives 102, 105, 109, 111 et 113 **non examinés**.

## 10.1 Ce que dit la source

- **Diapo 100** : les structures de contrôle conditionnent l'exécution d'un bloc selon un ou plusieurs critères. En Java : `if-else`, `switch-case`, `for`, `for-each`, `while`, `do-while`.
- **Diapo 101** : `if-else` : le bloc est exécuté une seule fois si la condition est vraie.
  ```java
  if (expression) {
      // statements
  } else {
      // some other code
  }
  ```
- **Diapo 103** : `switch-case` : aiguillage vers le bloc correspondant à la valeur.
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
- **Diapo 104** : types acceptés par `switch` : primitifs et enveloppes `int` (`Integer`), `short` (`Short`), `byte` (`Byte`), `char` (`Char`), plus `String` et les énumérations.
- **Diapo 105** : exemple (image).
- **Diapo 106** : boucle = répétition tant que la condition est vraie ; trois formes : `while`, `for`/`for-each`, `do-while` ; `break` et `continue` pour interrompre ou poursuivre.
- **Diapo 107** :
  ```java
  for (Init.; test; Maj.) { /* code */ }
  for (type variable : collection) { /* code */ }
  ```
- **Diapo 108** :
  ```java
  while (testExpression) { /* codes */ }
  do { /* codes */ } while (testExpression);
  ```
- **Diapo 109** : boucles infinies (exemples en image).
- **Diapos 110–113** : `break`, `continue` et exemples.

## 10.2 Points clés à retenir

- `if` / `else if` / `else` s'évaluent dans l'ordre ; `switch` teste l'égalité.
- Sans `break`, un `case` « tombe » dans le suivant (*fall-through*), parfois volontaire.
- `for` est adapté quand le nombre d'itérations est connu ; `while` quand il dépend d'une condition ; `do-while` garantit au moins une exécution.
- `break` sort de la boucle (ou du `switch`) ; `continue` passe à l'itération suivante.
- Une boucle `for-each` ne permet pas de modifier la structure pendant le parcours (pas de suppression sûre).

## 10.3 Corrections et nuances

**Correction (diapo 104) : noms des enveloppes et types acceptés.**
L'enveloppe de `char` est `Character`, pas `Char`. `switch` accepte `byte`, `short`, `char`, `int` (et leurs enveloppes via l'unboxing), `String` (Java 7+) et `enum` ; il **n'accepte pas** `long`, `float`, `double`, `boolean`. Le support oublie de le préciser.

**Complément moderne (hors source) :** depuis Java 14, `switch` peut être une **expression** avec la syntaxe flèche :
```java
int jours = switch (mois) {
    case 2 -> 28;
    case 4, 6, 9, 11 -> 30;
    default -> 31;
};
```
Depuis Java 21, le filtrage de motifs (`case Integer i ->`) est également possible.

**Nuance (diapo 107) : `for-each`.**
La variable de boucle est une **copie** : affecter `variable` ne modifie pas le tableau. Pour modifier les éléments, utiliser un index. Pour supprimer pendant un parcours, utiliser un `Iterator.remove()`.

**Précision (diapo 108) :** `do-while` s'exécute au moins une fois, même si la condition est fausse dès le départ. Le support écrit `While` avec une majuscule dans la syntaxe ; le mot-clé est `while`.

**Précision (diapo 101) :** toujours mettre des accolades, même pour une instruction : cela évite le piège du `else` associé au mauvais `if`.

**Précision (diapo 110/112) :** `break` et `continue` peuvent porter sur une boucle étiquetée (`label: for (...) { ... break label; }`).

## 10.4 Diapositives visuelles non examinées

- **Diapo 99** : page de section.
- **Diapo 102** : exemple `if`.
- **Diapo 105** : exemple `switch`.
- **Diapo 109** : exemples de boucles infinies.
- **Diapos 111, 113** : exemples `break`/`continue`.

## 10.5 Références

- Source : diapositives 99–113.
- Chapitre lié : 9 (opérateurs), 11 (tableaux).
- Exercices liés : TD1 Ex.1 (boucles éventuelles), TD2 Ex.3 (moyenne), TD2 Ex.4 (tris).
