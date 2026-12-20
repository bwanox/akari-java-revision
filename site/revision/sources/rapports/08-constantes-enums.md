# Chapitre 8 — Constantes (`final`) et énumérations (diapositives 85–88)

> **Source** : diapositives 85 à 88.
> **Statut** : texte extrait ; diapositive 88 essentiellement visuelle.

## 8.1 Ce que dit la source

- **Diapo 85** : une **constante** est une valeur qui reste inchangée.
  - syntaxe : `final <TYPE> <NomConstante>;`
  - portée et durée de vie identiques à celles des variables ;
  - certaines constantes du langage sont précédées de `static` ;
  - exemple : `Final double TTVA = 1.2;`
- **Diapo 86** : une **énumération** est une liste de valeurs constantes.
  ```java
  public enum <NOMENUM> {
      Valeur1,
      Valeur2,
      ...
  }
  <NOMENUM> <VARIABLE>;
  <VARIABLE> = <NOMENUM>.VALEURi;
  ```
- **Diapo 87** : exemple `Jours` (LUNDI…DIMANCHE), puis `Jours repere; Repere = Jours.LUNDI;`.
- **Diapo 88** : exemple (image non examinée).

## 8.2 Points clés à retenir

- `final` interdit la **réaffectation** de la variable, pas la modification de l'objet qu'elle référence.
- Une constante partagée est conventionnellement `public static final` et nommée en MAJUSCULES (`MAX_VITESSE`).
- Un `enum` Java est un **type de classe spécial** : les valeurs sont des instances uniques et comparables avec `==`.
- `enum` fonctionne avec `switch`, possède `name()`, `ordinal()`, `values()`, `valueOf()`, et peut avoir champs, constructeurs et méthodes.

## 8.3 Corrections et nuances

**Correction (diapo 85) : casse et syntaxe.**
`Final double TTVA = 1.2;` ne compile pas : le mot-clé est `final`, en minuscules. La forme correcte est :
```java
static final double TTVA = 1.2;
```
(ou `final double TTVA = 1.2;` pour une constante d'instance). Par convention, une constante se nomme en majuscules : `TVA`.

**Nuance (diapo 85) : `final` n'implique pas l'immuabilité profonde.**
```java
final StringBuilder sb = new StringBuilder("a");
sb.append("b");        // autorisé : l'objet est modifié
// sb = new StringBuilder(); // interdit : la référence est finale
```
Pour une constante vraiment immuable, utiliser des types immuables (`String`, `Integer`, `LocalDate`, `record` avec champs finaux…).

**Correction (diapo 87) : virgule manquante et casse.**
```java
public enum Jours {
    LUNDI, MARDI, MERCREDI, JEUDI, VENDREDI, SAMEDI, DIMANCHE
}
Jours repere = Jours.LUNDI;
```
Le support omet la virgule avant `DIMANCHE` et écrit `Repere`/`repere` avec des casses différentes pour la même variable.

**Précision :** `ordinal()` renvoie la position (0-based), fragile si l'ordre change ; préférer un champ explicite si la valeur doit être stable.

## 8.4 Diapositives visuelles non examinées

- **Diapo 88** : exemple d'énumération (image) **non examiné**.

## 8.5 Références

- Source : diapositives 85–88.
- Chapitre lié : 7 (variables et types), 10 (`switch` sur `enum`), 16 (`final` sur méthodes/classes).
