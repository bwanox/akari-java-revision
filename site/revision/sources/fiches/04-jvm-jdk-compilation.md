# Chapitre 4 — JVM, JRE, JDK et compilation (diapositives 22–28)

**Diapositives 22–28** · résumé mobile · source détaillée : `akari-java-v2-docs/cours/04-jvm-jdk-compilation.md`

> **Lecture** : le texte vient des diapositives dépouillées. Les mentions **Correction**, **Nuance** ou **Proposition** signalent un écart ou un ajout par rapport au support ; ils sont regroupés dans la section dédiée. Les images non examinées ne sont pas décrites.

## L'essentiel (synthèse de la source)

- **JDK ⊃ JRE ⊃ JVM** : le JDK ajoute les outils de développement (`javac`, `java`, `jar`, `javadoc`, `jshell`…).
- `javac` produit du **bytecode** ; la JVM l'exécute.
- La JVM est un **interpréteur** de bytecode, avec compilation **JIT** (*just-in-time*) des portions chaudes en code natif.
- Le bytecode est portable ; la JVM est spécifique à l'OS et à l'architecture.

## Corrections, nuances et ajouts

- **Correction (diapo 22) : le JRE ne contient pas le compilateur.** Le JRE fournit la JVM et les bibliothèques d'exécution ; `javac` fait partie du **JDK**, pas du JRE. Formulation plus juste : JRE = JVM + bibliothèques standard ; JDK = JRE + outils de développement (dont le compilateur).
- **Correction (diapo 22) : la JVM ne compile pas le source Java.** La JVM ne « compile » pas le code Java source : c'est `javac` qui traduit `.java` en bytecode `.class`. La JVM charge, vérifie et exécute le bytecode ; son compilateur JIT peut ensuite traduire le bytecode en code natif à l'exécution.
- **Correction (diapo 23) : « environnement d'exécution pour produire le byte-code ».** Le bytecode est produit par le compilateur, en amont. La JVM comprend : un chargeur de classes, un vérificateur de bytecode, un moteur d'exécution (interpréteur + JIT), et un gestionnaire de mémoire (tas, ramasse-miettes, piles de threads).
- **Correction (diapo 28) : Java n'est pas « purement orienté objet ».** Java possède des **types primitifs** (`int`, `double`, `char`, `boolean`…) qui ne sont pas des objets, ainsi que des méthodes et des champs statiques. On dit plutôt que Java est un langage orienté objet (avec des primitives).
- **Nuance (diapo 28) : « déclaration d'objet uniquement par `new` ».** Créer un objet passe bien par `new` (ou une fabrique, la désérialisation, la réflexion, un `record`, une énumération…), mais on peut **déclarer** une variable de type objet sans l'instancier : `Voiture v;` ou `Voiture v = null;`. Le support confond déclaration et instanciation.
- **Nuance (diapo 28) : pointeurs et références.** Java n'expose pas de pointeurs arithmétiques, mais les variables d'objet sont des **références** comparables à des pointeurs gérés. Une référence peut être `null` et provoquer une `NullPointerException`.
- **Nuance (diapo 26) :** la distinction compilation/interprétation est pédagogique ; en pratique, Java est **compilé** en bytecode puis **exécuté** par une JVM qui interprète et compile à la volée (JIT), et même la compilation AOT existe (GraalVM native-image).

## Source et couverture

- **Source** : diapositives 22–28 du PPTX.
- **Non examiné** : 22, 23, 24, 25, 26, 27 (diapositives essentiellement visuelles, contenu non transcrit).
- **Fiche détaillée** : `akari-java-v2-docs/cours/04-jvm-jdk-compilation.md` ; matrice complète : `akari-java-v2-docs/couverture/MATRICE_COUVERTURE.md`.
- **Fidélité** : résumé du texte extrait ; aucune image n'est décrite ni inventée.
