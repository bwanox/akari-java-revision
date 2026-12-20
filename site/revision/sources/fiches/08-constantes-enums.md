# Chapitre 8 — Constantes (`final`) et énumérations (diapositives 85–88)

**Diapositives 85–88** · résumé mobile · source détaillée : `akari-java-v2-docs/cours/08-constantes-enums.md`

> **Lecture** : le texte vient des diapositives dépouillées. Les mentions **Correction**, **Nuance** ou **Proposition** signalent un écart ou un ajout par rapport au support ; ils sont regroupés dans la section dédiée. Les images non examinées ne sont pas décrites.

## L'essentiel (synthèse de la source)

- `final` interdit la **réaffectation** de la variable, pas la modification de l'objet qu'elle référence.
- Une constante partagée est conventionnellement `public static final` et nommée en MAJUSCULES (`MAX_VITESSE`).
- Un `enum` Java est un **type de classe spécial** : les valeurs sont des instances uniques et comparables avec `==`.
- `enum` fonctionne avec `switch`, possède `name()`, `ordinal()`, `values()`, `valueOf()`, et peut avoir champs, constructeurs et méthodes.

## Corrections, nuances et ajouts

- **Correction (diapo 85) : casse et syntaxe.** `Final double TTVA = 1.2;` ne compile pas : le mot-clé est `final`, en minuscules. La forme correcte est : (code : bloc 2) (ou `final double TTVA = 1.2;` pour une constante d'instance). Par convention, une constante se nomme en majuscules : `TVA`.
- **Nuance (diapo 85) : `final` n'implique pas l'immuabilité profonde.** (code : bloc 3) Pour une constante vraiment immuable, utiliser des types immuables (`String`, `Integer`, `LocalDate`, `record` avec champs finaux…).
- **Correction (diapo 87) : virgule manquante et casse.** (code : bloc 4) Le support omet la virgule avant `DIMANCHE` et écrit `Repere`/`repere` avec des casses différentes pour la même variable.
- **Précision :** `ordinal()` renvoie la position (0-based), fragile si l'ordre change ; préférer un champ explicite si la valeur doit être stable.

## Syntaxe et exemples (blocs de code de la fiche)

### Bloc 1

```java
  public enum <NOMENUM> {
      Valeur1,
      Valeur2,
      ...
  }
  <NOMENUM> <VARIABLE>;
  <VARIABLE> = <NOMENUM>.VALEURi;
  
```

### Bloc 2

```java
static final double TTVA = 1.2;
```

### Bloc 3

```java
final StringBuilder sb = new StringBuilder("a");
sb.append("b");        // autorisé : l'objet est modifié
// sb = new StringBuilder(); // interdit : la référence est finale
```

### Bloc 4

```java
public enum Jours {
    LUNDI, MARDI, MERCREDI, JEUDI, VENDREDI, SAMEDI, DIMANCHE
}
Jours repere = Jours.LUNDI;
```

## Source et couverture

- **Source** : diapositives 85–88 du PPTX.
- **Non examiné** : 88 (diapositives essentiellement visuelles, contenu non transcrit).
- **Fiche détaillée** : `akari-java-v2-docs/cours/08-constantes-enums.md` ; matrice complète : `akari-java-v2-docs/couverture/MATRICE_COUVERTURE.md`.
- **Fidélité** : résumé du texte extrait ; aucune image n'est décrite ni inventée.
