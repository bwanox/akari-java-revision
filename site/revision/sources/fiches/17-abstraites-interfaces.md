# Chapitre 17 — Classes abstraites et interfaces (diapositives 221–225)

**Diapositives 221–225** · résumé mobile · source détaillée : `akari-java-v2-docs/cours/17-abstraites-interfaces.md`

> **Lecture** : le texte vient des diapositives dépouillées. Les mentions **Correction**, **Nuance** ou **Proposition** signalent un écart ou un ajout par rapport au support ; ils sont regroupés dans la section dédiée. Les images non examinées ne sont pas décrites.

## L'essentiel (synthèse de la source)

- Classe abstraite : `abstract`, non instanciable, peut avoir des constructeurs (appelés par les sous-classes), des champs d'instance et des méthodes concrètes.
- Interface : contrat ; en Java, un type peut implémenter plusieurs interfaces.
- Une classe qui n'implémente pas toutes les méthodes abstraites doit elle-même être abstraite.
- Depuis Java 8 : méthodes `default` et `static` dans les interfaces ; depuis Java 9 : méthodes `private`.

## Corrections, nuances et ajouts

- **Correction (diapo 224) : définition d'une interface obsolète.** Une interface Java moderne peut contenir : - des constantes implicitement `public static final` ; - des méthodes abstraites (implicitement `public abstract`) ; - des méthodes `default` (avec corps, Java 8) ; - des méthodes `static` (Java 8) ; - des méthodes `private` (Java 9+) ; - des types imbriqués (classes, interfaces, enums, annotations). Suite dans la fiche détaillée.
- **Correction (diapo 222) : syntaxe de la méthode abstraite.** La forme correcte est : (code : bloc 2) Une méthode abstraite ne peut pas être `private`, `static` ou `final` ; elle se termine par `;`, sans accolades.
- **Nuance : choisir entre classe abstraite et interface.** - Classe abstraite : état partagé, constructeurs, relations « est-un » et code commun. - Interface : contrat multiple, capacité transversale, découplage. On peut combiner : une classe abstraite qui implémente une interface.
- **Précision : conflit de `default`.** Si deux interfaces fournissent la même méthode `default`, la classe doit la redéfinir explicitement (`Interface.super.methode()` pour choisir).
- **Proposition (hors source) : exemple.** (code : bloc 3)

## Syntaxe et exemples (blocs de code de la fiche)

### Bloc 1

```java
  abstract class A { ... }
  class A { ... abstract public type methode(type ...); ... } // selon le support
  
```

### Bloc 2

```java
abstract class A {
    abstract public int methode(int x); // pas de corps
}
```

### Bloc 3

```java
interface Forme {
    double aire();
    default String description() { return "Forme d'aire " + aire(); }
}
abstract class Base implements Forme {
    protected String nom;
    Base(String nom) { this.nom = nom; }
}
class Cercle extends Base {
    private final double r;
    Cercle(double r) { super("Cercle"); this.r = r; }
    @Override public double aire() { return Math.PI * r * r; }
}
```

## Source et couverture

- **Source** : diapositives 221–225 du PPTX.
- **Non examiné** : 221, 223, 225 (diapositives essentiellement visuelles, contenu non transcrit).
- **Fiche détaillée** : `akari-java-v2-docs/cours/17-abstraites-interfaces.md` ; matrice complète : `akari-java-v2-docs/couverture/MATRICE_COUVERTURE.md`.
- **Fidélité** : résumé du texte extrait ; aucune image n'est décrite ni inventée.
