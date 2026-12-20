# Chapitre 18 — Classes internes et anonymes (diapositives 226–231)

**Diapositives 226–231** · résumé mobile · source détaillée : `akari-java-v2-docs/cours/18-classes-internes.md`

> **Lecture** : le texte vient des diapositives dépouillées. Les mentions **Correction**, **Nuance** ou **Proposition** signalent un écart ou un ajout par rapport au support ; ils sont regroupés dans la section dédiée. Les images non examinées ne sont pas décrites.

## L'essentiel (synthèse de la source)

- Quatre formes principales :
  1. **classe interne membre** (non statique) : `Outer.Inner i = outer.new Inner();` ;
  2. **classe imbriquée statique** : `Outer.Nested n = new Outer.Nested();` ;
  3. **classe locale** : déclarée dans une méthode ;
  4. **classe anonyme** : `new Interface() { ... }`.
- Une classe interne non statique possède une référence implicite vers l'instance externe (`Outer.this`).
- Une classe locale peut capturer les variables locales **effectivement finales** (ou finales depuis Java 8).
- Les classes anonymes sont utiles pour les auditeurs et callbacks ; les lambdas les remplacent souvent pour les interfaces fonctionnelles (Java 8).

## Corrections, nuances et ajouts

- **Correction (diapo 227) : membres statiques dans une classe interne.** Depuis **Java 16** (JEP 395), une classe interne non statique peut déclarer des membres statiques (champs, méthodes, types). Une classe **imbriquée statique** a toujours pu avoir des membres statiques. La règle du support est donc datée (Java 15 et avant).
- **Précision (diapo 228) : syntaxe.** (code : bloc 1) Pour une classe imbriquée statique : `Outer.Nested n = new Outer.Nested();`.
- **Précision (diapo 231) : classes anonymes.** Une classe anonyme ne peut pas avoir de constructeur explicite (elle en hérite), elle capture l'environnement, et `this` désigne l'instance anonyme (`Outer.this` pour l'externe). Depuis Java 16, `instanceof` avec motif et les records simplifient certains usages.
- **Nuance : `static` dans une interface.** Une classe déclarée dans une interface est implicitement `public static`.
- **Proposition (hors source) : exemple.** (code : bloc 2)

## Syntaxe et exemples (blocs de code de la fiche)

### Bloc 1

```java
Outer outer = new Outer();
Outer.Inner inner = outer.new Inner();
```

### Bloc 2

```java
class Externe {
    private int valeur = 42;
    class Interne { int lire() { return valeur; } }
    static class Imbriquee { int x; }
    Runnable r = new Runnable() {
        @Override public void run() { System.out.println(valeur); }
    };
}
```

## Source et couverture

- **Source** : diapositives 226–231 du PPTX.
- **Non examiné** : 226, 228, 229 (diapositives essentiellement visuelles, contenu non transcrit).
- **Fiche détaillée** : `akari-java-v2-docs/cours/18-classes-internes.md` ; matrice complète : `akari-java-v2-docs/couverture/MATRICE_COUVERTURE.md`.
- **Fidélité** : résumé du texte extrait ; aucune image n'est décrite ni inventée.
