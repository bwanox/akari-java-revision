# Chapitre 18 — Classes internes et anonymes (diapositives 226–231)

> **Source** : diapositives 226 à 231.
> **Statut** : texte extrait ; exemples des diapositives 228 et 229 **non examinés**.

## 18.1 Ce que dit la source

- **Diapo 227** : classes internes (imbriquées) déclarées dans une classe englobante ou dans une méthode locale.
  - améliorent la maintenance et la localisation du code ;
  - une classe interne accède à **tous** les membres de la classe englobante, même privés ;
  - l'ordre de déclaration est libre ;
  - elles peuvent être `static` ou non ; le support affirme qu'on ne déclare pas de membre statique dans une classe interne ;
  - une classe interne `static` voit son espace de noms rattaché à la classe englobante.
- **Diapo 228** : pour instancier un objet de la classe interne, il faut d'abord créer un objet de la classe externe (image).
- **Diapo 229** : classe interne déclarée dans une méthode : portée locale à la méthode ; l'objet doit être instancié dans la méthode.
- **Diapo 230** :
  - les classes internes sont `static` ou non, déclarées dans une classe ou une méthode ;
  - une classe interne `static` est un membre statique de la classe externe ; on peut y accéder sans instancier l'externe ;
  - comme tout membre statique, elle n'accède pas aux variables d'instance de la classe externe.
- **Diapo 231** : **classe anonyme** : classe interne sans nom, déclarée et instanciée en même temps ; utilisée notamment pour redéfinir une méthode d'une classe ou d'une interface.

## 18.2 Points clés à retenir

- Quatre formes principales :
  1. **classe interne membre** (non statique) : `Outer.Inner i = outer.new Inner();` ;
  2. **classe imbriquée statique** : `Outer.Nested n = new Outer.Nested();` ;
  3. **classe locale** : déclarée dans une méthode ;
  4. **classe anonyme** : `new Interface() { ... }`.
- Une classe interne non statique possède une référence implicite vers l'instance externe (`Outer.this`).
- Une classe locale peut capturer les variables locales **effectivement finales** (ou finales depuis Java 8).
- Les classes anonymes sont utiles pour les auditeurs et callbacks ; les lambdas les remplacent souvent pour les interfaces fonctionnelles (Java 8).

## 18.3 Corrections et nuances

**Correction (diapo 227) : membres statiques dans une classe interne.**
Depuis **Java 16** (JEP 395), une classe interne non statique peut déclarer des membres statiques (champs, méthodes, types). Une classe **imbriquée statique** a toujours pu avoir des membres statiques. La règle du support est donc datée (Java 15 et avant).

**Précision (diapo 228) : syntaxe.**
```java
Outer outer = new Outer();
Outer.Inner inner = outer.new Inner();
```
Pour une classe imbriquée statique : `Outer.Nested n = new Outer.Nested();`.

**Précision (diapo 231) : classes anonymes.**
Une classe anonyme ne peut pas avoir de constructeur explicite (elle en hérite), elle capture l'environnement, et `this` désigne l'instance anonyme (`Outer.this` pour l'externe). Depuis Java 16, `instanceof` avec motif et les records simplifient certains usages.

**Nuance : `static` dans une interface.** Une classe déclarée dans une interface est implicitement `public static`.

**Proposition (hors source) : exemple.**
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

## 18.4 Diapositives visuelles non examinées

- **Diapo 226** : page de section.
- **Diapo 228** : exemple d'instanciation (image).
- **Diapo 229** : exemple de classe locale (image).

## 18.5 Références

- Source : diapositives 226–231.
- Chapitres liés : 15 (classes), 17 (interfaces).
- Exercices liés : TD2 Ex.1 (`Voiture` et sa pile interne), TD2 Ex.2 (`Étudiant` interne à `Cours<T>`), TD2 Ex.4 (`Livre` interne à `Bibliothèque`).
