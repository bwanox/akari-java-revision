# Chapitre 17 — Classes abstraites et interfaces (diapositives 221–225)

> **Source** : diapositives 221 à 225.
> **Statut** : texte extrait ; exemples des diapositives 223 et 225 **non examinés**.

## 17.1 Ce que dit la source

- **Diapo 222 : classes abstraites.**
  - une classe abstraite est une classe modèle qui ne permet pas d'instancier des objets ;
  - elle sert à l'héritage et peut contenir méthodes et champs comme une classe simple ;
  - elle peut contenir une **méthode abstraite** (prototype seul, publique), et toute classe contenant une méthode abstraite est abstraite.
  ```java
  abstract class A { ... }
  class A { ... abstract public type methode(type ...); ... } // selon le support
  ```
- **Diapo 223** : exemple (image).
- **Diapo 224 : interface.**
  - « une interface est une classe abstraite n'implémentant aucune méthode, ni champs. Uniquement des constantes et méthodes abstraites » ;
  - elle oblige les classes dérivées à redéfinir les méthodes abstraites ;
  - une classe peut implémenter une ou plusieurs interfaces ;
  - syntaxe : `public interface I { ... int methode(...); }`.
- **Diapo 225** : exemple ; remarque : `class A implements I, II...`.

## 17.2 Points clés à retenir

- Classe abstraite : `abstract`, non instanciable, peut avoir des constructeurs (appelés par les sous-classes), des champs d'instance et des méthodes concrètes.
- Interface : contrat ; en Java, un type peut implémenter plusieurs interfaces.
- Une classe qui n'implémente pas toutes les méthodes abstraites doit elle-même être abstraite.
- Depuis Java 8 : méthodes `default` et `static` dans les interfaces ; depuis Java 9 : méthodes `private`.

## 17.3 Corrections et nuances

**Correction (diapo 224) : définition d'une interface obsolète.**
Une interface Java moderne peut contenir :
- des constantes implicitement `public static final` ;
- des méthodes abstraites (implicitement `public abstract`) ;
- des méthodes `default` (avec corps, Java 8) ;
- des méthodes `static` (Java 8) ;
- des méthodes `private` (Java 9+) ;
- des types imbriqués (classes, interfaces, enums, annotations).

Elle ne peut pas avoir de champs d'instance ni de constructeurs. Depuis Java 15/17, `sealed` permet aussi de restreindre les implémentations.

**Correction (diapo 222) : syntaxe de la méthode abstraite.**
La forme correcte est :
```java
abstract class A {
    abstract public int methode(int x); // pas de corps
}
```
Une méthode abstraite ne peut pas être `private`, `static` ou `final` ; elle se termine par `;`, sans accolades.

**Nuance : choisir entre classe abstraite et interface.**
- Classe abstraite : état partagé, constructeurs, relations « est-un » et code commun.
- Interface : contrat multiple, capacité transversale, découplage.
On peut combiner : une classe abstraite qui implémente une interface.

**Précision : conflit de `default`.**
Si deux interfaces fournissent la même méthode `default`, la classe doit la redéfinir explicitement (`Interface.super.methode()` pour choisir).

**Proposition (hors source) : exemple.**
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

## 17.4 Diapositives visuelles non examinées

- **Diapo 221** : page de section.
- **Diapo 223** : exemple de classe abstraite.
- **Diapo 225** : exemple d'interface.

## 17.5 Références

- Source : diapositives 221–225.
- Chapitres liés : 16 (héritage), 18 (classes internes).
- Exercices liés : TD1 Ex.5 (`Crashable` est une interface), TD1 Ex.6 (classes d'élus dérivées), TD2 Ex.5 (authentification par interface `Personne`).
