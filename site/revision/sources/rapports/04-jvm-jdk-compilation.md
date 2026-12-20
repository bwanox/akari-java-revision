# Chapitre 4 — JVM, JRE, JDK et compilation (diapositives 22–28)

> **Source** : diapositives 22 à 28.
> **Statut** : texte extrait ; chaînes de compilation et schémas des diapositives 22 à 27 **non examinés**.

## 4.1 Ce que dit la source

- **Diapo 22** :
  - **JVM** : machine virtuelle Java (machine abstraite), permettant « à la fois la compilation et l'interprétation du code java » ;
  - **JRE** : environnement de compilation et d'exécution (JRE = JVM + autres) ;
  - **JDK** : contient en plus du JRE l'environnement de développement (JDK = JRE + autres).
- **Diapo 23** : la JVM assure la portabilité par rapport aux machines réelles ; elle est composée d'un environnement d'exécution « pour produire le byte-code », d'un chargeur de classes et d'un gestionnaire de mémoire. Le programme Java est compilé par `javac` en bytecode `.class`, puis la JVM l'interprète en code machine. Commandes sous Windows : `javac NomFichier.java` puis `java nomfichier`.
- **Diapos 24–27** : traduction d'une langue source vers une langue cible : compilation (traduction en entier) vs interprétation (ligne par ligne) ; chaîne de compilation : analyse lexicale, syntaxique, sémantique, génération de code intermédiaire, optimisation, génération de code. Java combine les deux : compilation en bytecode, puis interprétation du bytecode par la JVM.
- **Diapo 28** : comparaison C++ / Java :
  - C++ : exécutable dépendant de l'architecture ; pointeurs ; `new`/`delete` ; héritage public/privé/protégé et multiple ;
  - Java : bytecode interprété, portabilité ; pas de pointeurs mais des références ; `new` sans `delete`, ramasse-miettes ; héritage « public » et simple ; nouveautés : classe `Object` racine, interfaces, classes et méthodes `final`.

## 4.2 Points clés à retenir

- **JDK ⊃ JRE ⊃ JVM** : le JDK ajoute les outils de développement (`javac`, `java`, `jar`, `javadoc`, `jshell`…).
- `javac` produit du **bytecode** ; la JVM l'exécute.
- La JVM est un **interpréteur** de bytecode, avec compilation **JIT** (*just-in-time*) des portions chaudes en code natif.
- Le bytecode est portable ; la JVM est spécifique à l'OS et à l'architecture.

## 4.3 Corrections et nuances

**Correction (diapo 22) : le JRE ne contient pas le compilateur.**
Le JRE fournit la JVM et les bibliothèques d'exécution ; `javac` fait partie du **JDK**, pas du JRE. Formulation plus juste : JRE = JVM + bibliothèques standard ; JDK = JRE + outils de développement (dont le compilateur).

**Correction (diapo 22) : la JVM ne compile pas le source Java.**
La JVM ne « compile » pas le code Java source : c'est `javac` qui traduit `.java` en bytecode `.class`. La JVM charge, vérifie et exécute le bytecode ; son compilateur JIT peut ensuite traduire le bytecode en code natif à l'exécution.

**Correction (diapo 23) : « environnement d'exécution pour produire le byte-code ».**
Le bytecode est produit par le compilateur, en amont. La JVM comprend : un chargeur de classes, un vérificateur de bytecode, un moteur d'exécution (interpréteur + JIT), et un gestionnaire de mémoire (tas, ramasse-miettes, piles de threads).

**Correction (diapo 28) : Java n'est pas « purement orienté objet ».**
Java possède des **types primitifs** (`int`, `double`, `char`, `boolean`…) qui ne sont pas des objets, ainsi que des méthodes et des champs statiques. On dit plutôt que Java est un langage orienté objet (avec des primitives).

**Nuance (diapo 28) : « déclaration d'objet uniquement par `new` ».**
Créer un objet passe bien par `new` (ou une fabrique, la désérialisation, la réflexion, un `record`, une énumération…), mais on peut **déclarer** une variable de type objet sans l'instancier : `Voiture v;` ou `Voiture v = null;`. Le support confond déclaration et instanciation.

**Nuance (diapo 28) : pointeurs et références.**
Java n'expose pas de pointeurs arithmétiques, mais les variables d'objet sont des **références** comparables à des pointeurs gérés. Une référence peut être `null` et provoquer une `NullPointerException`.

**Nuance (diapo 26) :** la distinction compilation/interprétation est pédagogique ; en pratique, Java est **compilé** en bytecode puis **exécuté** par une JVM qui interprète et compile à la volée (JIT), et même la compilation AOT existe (GraalVM native-image).

## 4.4 Diapositives visuelles non examinées

- **Diapo 22** : schémas `image31.png`/`image32.png` JRE/JDK **non transcrits**.
- **Diapo 23** : architecture JVM `image33.png` **non transcrite**.
- **Diapo 24** : schéma `image34.png`/`image35.png` compilation/interprétation **non transcrit**.
- **Diapo 25** : chaîne de compilation illustrée **non transcrite**.
- **Diapo 26** : traduction de langues **non transcrite**.
- **Diapo 27** : schéma compilation + interprétation **non transcrit**.

## 4.5 Références

- Source : diapositives 22–28.
- À rapprocher du chapitre 3 (histoire) et du chapitre 5 (premier programme).
- TD associés : TD2 Ex.5 à Ex.7 exigent une base de données et des bibliothèques externes ; voir `td/TD2.md`.
