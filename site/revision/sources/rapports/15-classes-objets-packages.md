# Chapitre 15 — Classes, objets, méthodes, packages et modules (diapositives 166–192)

> **Source** : diapositives 166 à 192.
> **Statut** : texte extrait ; exemples des diapositives 171, 173, 180, 183 et 185–187 **non examinés**.

## 15.1 Ce que dit la source

- **Diapo 167** : une **classe** regroupe données et fonctions membres (**méthodes**) qui les manipulent ; évolution de la structure. Un **objet** est un exemplaire d'une classe (instance).
- **Diapo 168** : instanciation : `<nomclasse> obj = new nomclasse();` ; la variable contient les champs de l'objet.
- **Diapo 169** : **encapsulation** : mécanisme qui interdit l'accès à certaines données depuis l'extérieur ; l'utilisateur passe par les méthodes publiques ; vue externe = boîte noire.
- **Diapo 170** : mise en œuvre : `public`, `private`, `protected`, défaut. En Java, on déclare les champs `private` et on fournit des accesseurs (`get`) et modificateurs (`set`) publics. Pour un champ `static` : `<nomclasse>.<nomchamps> = valeur;`.
- **Diapo 171** : exemple champs `static` vs non `static` (image).
- **Diapo 172** : une méthode possède nom, paramètres, valeur de retour, visibilité :
  ```java
  modifier returnType nomMethode(parameters) {
      // corps
  }
  ```
- **Diapo 173** : accesseurs (*getter*) ne modifient pas l'état ; modificateurs (*setter*) le peuvent.
- **Diapo 174** : **constructeur** : même nom que la classe, pas de valeur de retour, appelé à la création. Constructeur par défaut (sans argument, généré si aucun constructeur explicite), avec arguments, de copie (clonage).
- **Diapos 175–176** : exemple de la classe `rectangle` (nom en minuscule dans la source) avec constructeurs par défaut, par copie et avec arguments ; la classe a `hauteur` et `largeur` publics.
- **Diapo 177** : **destructeur** : automatique en Java grâce au **ramasse-miettes** (*garbage collector*) ; pas de méthode de destruction comme en C++ ; quand aucune référence ne subsiste, l'objet est candidat au ramasse-miettes.
- **Diapo 178** : méthode classique (d'instance) : syntaxe `<VISIBILITÉ> <TYPE DE RETOUR> NOM (TYPE ARG...) { ... }`.
- **Diapo 179** : méthode **statique** (de classe) : partagée entre les objets ; appelable sans instance, par son nom ou `NomClasse.methode(...)` ; ne peut manipuler directement que les membres statiques ; exemple : `main`.
- **Diapo 180** : exemples de méthode classique et de méthode statique (code visible).
- **Diapo 181** : arguments muets (paramètres de la signature) vs arguments effectifs (à l'appel) ; `Obj1.methodeClassique(argEffectif...)` ou `NomClass.methodeStatique(argEffectif...)`.
- **Diapo 182** : transmission des arguments : « passage par valeur » pour les primitifs (copie, aucune incidence sur l'argument effectif) ; « passage par référence » pour les objets (copie de la référence : l'objet référencé peut être modifié).
- **Diapo 183** : suite : une méthode d'une classe A recevant un objet de classe B n'a pas accès aux champs/méthodes privés de cet objet.
- **Diapo 184** : **surcharge** (ou « surdéfinition ») : même nom, plusieurs significations ; s'applique aux méthodes d'une classe, y compris statiques ; le compilateur choisit selon le nombre et le type des arguments ; impossible de surcharger en changeant seulement le type de retour.
- **Diapo 185** : exemple (image).
- **Diapo 186–187** : `this` : instance courante de la classe.
- **Diapo 188** : **récursivité** : une méthode qui s'appelle elle-même.
- **Diapos 189–190** : **packages** : espaces de noms pour éviter les collisions, organiser, modulariser ; répertoire sous `src` ; `package nom;` en tête de fichier ; une classe n'appartient qu'à un package ; package par défaut si absent ; sous-packages ; `import` après le `package` ; `package-info.java`.
- **Diapos 191–192** : **modules** (Java 9+) : ensemble de classes et de packages (répertoire ou JAR) ; `module-info.java` avec les modules requis et les packages exportés.

## 15.2 Points clés à retenir

- Encapsulation = champs privés + méthodes publiques, mais aussi invariants contrôlés dans les setters.
- Constructeur : pas de type de retour ; `this(...)` pour chaîner les constructeurs ; `super(...)` pour la classe mère.
- Surcharge (même nom, paramètres différents) ≠ redéfinition (même signature, sous-classe).
- `static` appartient à la classe, pas à l'instance.
- En Java, les arguments sont **toujours transmis par valeur** : pour un objet, la valeur transmise est la **référence**.

## 15.3 Corrections et nuances

**Correction (diapo 182–183) : Java n'a pas de « passage par référence ».**
Java est **toujours pas valeur** (*pass-by-value*). Pour un objet, la valeur copiée est la **référence**. Conséquences :
- la méthode peut modifier l'**état** de l'objet pointé ;
- elle ne peut pas réaffecter la variable de l'appelant à un autre objet.
```java
void f(int x) { x = 10; }                  // sans effet dehors
void g(int[] t) { t[0] = 10; }             // effet visible
void h(int[] t) { t = new int[]{1}; }      // sans effet dehors
```
Le vocabulaire « par référence » est un abus de langage fréquent mais faux en Java.

**Correction (diapo 174/177) : pas de destructeur en Java.**
Le ramasse-miettes libère la mémoire ; il n'y a pas de destructeur déterministe. Pour libérer des ressources, utiliser `try-with-resources` et `AutoCloseable.close()`. `finalize()` est déprécié et inutilisable.

**Correction (diapo 170) : `protected`.**
Le support restreint `protected` aux classes filles ; il donne aussi accès aux classes du **même package**.

**Correction (diapo 184/204) : vocabulaire surcharge / redéfinition.**
- **Surcharge** (*overloading*) : même nom, paramètres différents, résolution à la compilation.
- **Redéfinition** (*overriding*) : même signature, sous-classe, résolution dynamique.
Le mot « surdéfinition » est ambigu : le support l'emploie à la fois pour la surcharge (diapo 184) et pour la redéfinition (diapo 204). Il vaut mieux l'éviter.

**Précision (diapo 179) : méthodes statiques.**
Une méthode statique peut accéder aux membres d'instance **via une référence d'objet** (`obj.champ`), mais pas directement (`champ`). `this` est interdit dans une méthode statique.

**Nuance (diapo 189) : packages.**
Convention : nom de package en miroir d'un domaine (`fr.ensa.kenitra.poo`), tout en minuscules. Le package par défaut est déconseillé pour les classes publiées.

**Nuance (diapo 191) : modules.**
Les modules sont surtout utiles aux bibliothèques et aux gros projets ; un petit projet de cours fonctionne très bien sur le classpath sans `module-info.java`.

**Précision : convention de nommage.** Une classe s'écrit `Rectangle` (majuscule) ; la source utilise `rectangle` en minuscule, ce qui est correct syntaxiquement mais contraire à la convention.

## 15.4 Diapositives visuelles non examinées

- **Diapo 166** : page de section.
- **Diapo 171** : exemple `static` vs instance.
- **Diapo 173** : exemple getters/setters.
- **Diapo 180** : exemples de méthodes (le texte du code est visible dans le dump, mais la mise en forme ne l'est pas).
- **Diapo 183** : exemples de transmission d'arguments.
- **Diapos 185, 187** : exemples de surcharge et de `this`.
- **Diapo 190** : exemple d'`import`.

## 15.5 Références

- Source : diapositives 166–192.
- Chapitres liés : 7 (variables), 16 (héritage), 17 (abstraites/interfaces), 18 (classes internes).
- Exercices liés : TD1 Ex.1, Ex.2, Ex.6, Ex.7, Ex.8–10 ; TD2 Ex.1–4.
