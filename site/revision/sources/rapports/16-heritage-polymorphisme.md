# Chapitre 16 — Héritage, redéfinition et polymorphisme (diapositives 193–220)

> **Source** : diapositives 193 à 220.
> **Statut** : texte extrait ; exemples et tableaux des diapositives 195, 198, 199, 203, 205–206, 211, 218 et 220 **non examinés**.

## 16.1 Ce que dit la source

- **Diapo 194** : une classe peut hériter d'une autre : réutilisation, ajout de champs/méthodes. Classe fille = dérivée = sous-classe ; classe mère = super-classe.
- **Diapo 196** : `class ClasseDerivee extends ClasseBase { ... }`.
- **Diapo 197** : droits d'accès des membres :
  - `public` : toutes les classes ;
  - « rien » (*friendly*/package-private) : même paquetage ;
  - `private` : seulement la classe elle-même ;
  - `protected` : classes dérivées + même paquetage.
- **Diapo 198** : tableau récapitulatif (image).
- **Diapo 200** : constructeurs : la classe dérivée doit prendre en charge la construction de la classe de base ; le constructeur de la base est appelé **avant** celui de la dérivée, via `super` (première instruction).
- **Diapo 201** : `super()` sans argument provoque une erreur de compilation si la classe de base n'a pas de constructeur sans argument.
- **Diapo 202** : trois cas :
  1. la base et la dérivée ont au moins un constructeur public : la dérivée doit appeler un constructeur disponible de la base ;
  2. la base n'a aucun constructeur : la dérivée peut ne pas appeler explicitement (`super()` implicite vers le constructeur par défaut) ;
  3. la dérivée n'a aucun constructeur : la base doit avoir un constructeur public sans argument.
- **Diapo 203** : phases d'initialisation de l'objet (image).
- **Diapo 204** : redéfinition et « surdéfinition » :
  - redéfinition : même signature (nom + paramètres + type de retour) ;
  - surdéfinition : même nom, signature différente ;
  - « impossible de redéfinir/surdéfinir les méthodes statiques ».
- **Diapos 205–206** : exemples.
- **Diapo 207** : duplication (masquage) des champs : un champ de la dérivée peut porter le même nom qu'un champ de la base ; `super.n` désigne le champ de la base.
- **Diapo 208** : **polymorphisme** : interface unique (message) pour des entités de types différents ; permet de modifier le comportement d'une classe fille par rapport à sa mère.
- **Diapo 210** : la redéfinition exige une signature compatible ; la visibilité ne peut que s'élargir (`package` → `protected`/`public`, `protected` → `public`, `public` reste `public`) ; les méthodes `private` ne sont pas polymorphes.
- **Diapo 211** : polymorphisme et tableaux (image).
- **Diapo 212** : `@Override` : annotation qui force le compilateur à vérifier la signature redéfinie.
- **Diapo 213** : les méthodes `static` ne supportent pas la redéfinition.
- **Diapos 214–216** : `Object` :
  - toutes les classes dérivent de `Object` ;
  - une variable `Object` peut référencer n'importe quel objet ;
  - `toString` et `equals` sont héritées ;
  - `toString` par défaut : nom de classe + `@` + code de hachage hexadécimal ;
  - `==` compare les références ; `equals` est prévue pour le contenu.
- **Diapos 217–218** : **composition** : relation `est-un` (*is-a*, héritage) vs `a-un` (*has-a*, composition) ; ex. « la voiture est un véhicule » vs « le véhicule a des pneus ».
- **Diapos 219–220** : `final` : champ constant, méthode non redéfinissable, classe non dérivable.

## 16.2 Points clés à retenir

- `extends` : héritage simple de classe ; `implements` : interfaces multiples.
- `super(...)` doit être la première instruction du constructeur ; `this(...)` aussi.
- Une méthode redéfinie garde le même nom et les mêmes paramètres ; le type de retour peut être covariantly plus précis (depuis Java 5).
- `@Override` est une sécurité de compilation.
- La redéfinition est résolue à l'exécution selon le **type réel** de l'objet ; la surcharge selon le **type déclaré** des arguments, à la compilation.
- `Object` est la racine : `equals`, `hashCode`, `toString`, `getClass`, `clone`, `wait/notify`...

## 16.3 Corrections et nuances

**Correction (diapo 204/213) : les méthodes statiques ne sont ni surchargées ni redéfinies au sens du polymorphisme.**
Une méthode statique peut être **surchargée** (même nom, paramètres différents) et **masquée** (*hidden*) par une sous-classe, mais il n'y a pas de dispatching dynamique : `Base.m()` est appelée selon le type de la référence. Dire « impossible de redéfinir/surdéfinir » est ambigu : le bon terme est **masquage**.

**Correction (diapo 216) : « ne jamais utiliser `==` pour les objets ».**
C'est trop absolu. `==` teste l'**identité** (même objet) et est correct pour : `null`, les `enum`, et lorsque l'identité est explicitement voulue. `equals` teste le contenu, mais son implémentation par défaut dans `Object` est aussi l'identité. Règle pratique : `equals` pour comparer le contenu, `==` pour l'identité.

**Précision (diapo 216) : contrat `equals`/`hashCode`.**
Si `equals` est redéfinie, `hashCode` doit l'être aussi : deux objets égaux doivent avoir le même `hashCode`. Sinon, `HashMap`/`HashSet` se comportent mal. `equals` doit être réflexive, symétrique, transitive, cohérente et renvoyer `false` pour `null`.

**Correction (diapo 202) : cas constructeurs.**
Plus exactement, si la dérivée n'appelle pas `super(...)`, le compilateur insère `super()` : la base doit alors avoir un constructeur **accessible sans argument** (public, protected ou package selon la position). Le cas 3 du support est donc une conséquence, pas une règle différente.

**Précision (diapo 207) : champs masqués.**
Un champ n'est pas polymorphe : `super.n` ou `((Base)obj).n` accède au champ de la base. C'est une source de confusion ; éviter de dupliquer les noms de champs.

**Précision (diapo 211) : tableaux et polymorphisme.**
Un tableau de type `Base[]` peut contenir des `Derivee`. Attention : `Derivee[]` est un sous-type de `Base[]` (covariance), ce qui autorise des erreurs à l'exécution (`ArrayStoreException`) :
```java
Object[] t = new String[1];
t[0] = 42; // ArrayStoreException
```

**Nuance (diapo 217) : composition vs héritage.**
« Favoriser la composition sur l'héritage » est un principe classique : la composition est plus flexible et évite les hiérarchies rigides. Le support présente bien les deux, sans trancher.

**Précision (diapo 219) : `final`.**
Un champ `final` doit être initialisé (déclaration, bloc d'initialisation ou constructeur) ; une référence finale n'empêche pas la mutation de l'objet (voir chapitre 8).

**Proposition (hors source) : exemple minimal.**
```java
class Animal {
    void crier() { System.out.println("..."); }
}
class Chien extends Animal {
    @Override void crier() { System.out.println("Wouf"); }
}
Animal a = new Chien();
a.crier(); // Wouf : liaison dynamique
```

## 16.4 Diapositives visuelles non examinées

- **Diapo 193** : page de section.
- **Diapo 195** : exemple d'héritage.
- **Diapo 198** : tableau des droits d'accès.
- **Diapo 199** : exemple.
- **Diapo 203** : phases d'initialisation.
- **Diapos 205–206** : exemples redéfinition/surcharge.
- **Diapo 211** : polymorphisme et tableaux.
- **Diapo 218** : composition.
- **Diapo 220** : exemple `final`.

## 16.5 Références

- Source : diapositives 193–220.
- Chapitres liés : 15 (classes), 17 (abstraites/interfaces), 18 (internes).
- Exercices liés : TD1 Ex.5 (`Crashable`), TD1 Ex.6 (`Elu`, classes dérivées), TD2 Ex.3 (héritage `Personne` → `Eleve`).
