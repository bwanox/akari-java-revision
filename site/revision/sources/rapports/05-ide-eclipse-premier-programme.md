# Chapitre 5 — IDE Eclipse et premier programme (diapositives 29–54)

> **Source** : diapositives 29 à 54.
> **Statut** : texte extrait ; très nombreuses captures d'écran **non examinées** (diapositives 30–32, 35, 38–40, 43–44, 46, 48, 50–51, 53).
> **Remarque de contexte** : ce chapitre est daté (Eclipse Photon, Java 10, 2018). Les procédures d'installation peuvent avoir changé.

## 5.1 Ce que dit la source

- **Diapo 29** : un **IDE** regroupe éditeur de texte, compilateur, éditeur de liens, débogueur, documentation, gestion de versions, autocomplétion… Premier IDE historique : Maestro I (1977) ; en 2015 : Eclipse, Visual Studio, Vim, NetBeans.
- **Diapos 30–33** : présentation d'Eclipse. Eclipse est un IDE initié par IBM, annoncé en novembre 2001 ; il supporte Java, C/C++, PHP, JavaScript, COBOL, Python, C#… Il est multiplateforme (Windows, macOS, Linux) et décliné en Java SE, Java EE, Android, Cloud… La « dernière version » citée est **Photon** (Java 10).
- **Diapos 34–40** : installation : télécharger le JDK depuis Oracle, configurer `JAVA_HOME`, installer Eclipse, découvrir l'interface (explorateur de projets, éditeur, console, structure du fichier, menu).
- **Diapos 41–42** : découverte d'Eclipse : créer un projet, exécuter/déboguer, couverture de code, création de package/classe/interface/enum/annotation/JUnit.
- **Diapos 43–52** : premier programme « Bonjour » :
  - création du projet `bonjour`, du package `bonjour`, de la classe `Bonjour` ;
  - arborescence `src` (sources `.java`) et `bin` (bytecode `.class`), fichiers `.classpath` et `.project` ;
  - bibliothèque `JRE System Library` (archives `.jar`) ;
  - code :
    ```java
    public static void main(String[] args) {
        System.out.println("Bonjour");
    }
    ```
  - `println()` est une méthode de l'objet `System.out`, de la classe `PrintStream` ; `out` est un objet créé dans la classe `System`.
- **Diapo 52** : `main` est la première méthode exécutée ; elle ne retourne rien ; elle reçoit un tableau de `String` ; elle est `public` ; elle est `static` (appelable sans instance).
- **Diapo 54** : structure d'une classe :
  ```java
  public class <nomclasse> {
      //Zone de déclaration des données
      //Zone de déclaration des méthodes
      //Zone de déclaration d'autres classes
      public static void main(String[] args) {
          System.out.println("Bonjour");
      }
  }
  ```
  Le support affirme : une classe peut ne pas avoir de `main` ; une classe ne peut avoir qu'un seul `main` ; un projet peut contenir plusieurs classes, chacune avec ou sans `main`.

## 5.2 Points clés à retenir

- Un fichier `.java` = au plus une classe publique, dont le nom doit correspondre au nom du fichier.
- `javac` compile `.java` → `.class` ; `java` exécute la classe contenant `public static void main(String[] args)`.
- `System.out` est un `PrintStream` ; `System.in` un `InputStream` ; `System.err` un `PrintStream`.
- Eclipse distingue les erreurs de compilation (soulignées) des exceptions d'exécution (console).
- Convention : une classe commence par une majuscule ; un package est en minuscules.

## 5.3 Corrections et nuances

**Correction (diapo 33) : version d'Eclipse.** Photon (2018) n'est plus la version courante ; Eclipse publie des versions trimestrielles (2026-03, 2026-09…). Le cours doit être lu comme un tutoriel daté.

**Correction (diapo 42) : définition d'une interface.** Le support décrit une interface comme « un type particulier des classes, qui ne contiennent que les déclarations des variables et méthodes ». C'est incomplet depuis Java 8 : une interface peut avoir des méthodes `default` et `static`, et depuis Java 9 des méthodes `private`. Ses champs sont implicitement `public static final`. Voir chapitre 17.

**Correction (diapo 54) : « une seule méthode main ».** Une classe peut contenir plusieurs méthodes `main` **surchargées** (par exemple `main(int x)`), tant que la signature est différente. Le point d'entrée de la JVM est exactement :
```java
public static void main(String[] args)
```
Elle peut aussi être écrite `static public void main(String... args)` (même signature), ou avec `String[]`/`String...`.

**Précision (diapo 52) :** `main` est `static` parce que la JVM doit l'appeler sans instancier la classe ; `args` contient les arguments passés sur la ligne de commande.

**Précision (diapo 45) :** `src`/`bin` est l'organisation historique d'Eclipse. Avec Maven ou Gradle, on trouve plutôt `src/main/java` et `target/` ou `build/`.

**Nuance (diapo 29) :** « Visual Studio » n'est pas un IDE Java au sens strict (extension ou Visual Studio Code avec extensions) ; le support mélange des outils différents.

## 5.4 Diapositives visuelles non examinées

Les diapositives suivantes sont presque entièrement des captures d'écran, **non transcrites** :
- 30, 31, 32 : fenêtres d'Eclipse et logos ;
- 35 : page de téléchargement Oracle ;
- 38, 39 : écrans d'installation ;
- 40 : interface Eclipse annotée ;
- 43, 44 : création de projet ;
- 46 : arborescence et `JRE System Library` ;
- 48 : code `Bonjour` annoté ;
- 50, 51 : arborescence `src`/`bin` ;
- 53 : exécution du programme.

Elles restent consultables dans le PPTX d'origine ; aucune description de détail n'est inventée.

## 5.5 Code vérifiable

Le programme `Bonjour` est trivial et compilable (voir les solutions proposées dans `td/` pour des exemples plus complets) :
```java
public class Bonjour {
    public static void main(String[] args) {
        System.out.println("Bonjour");
    }
}
```
Sortie attendue : `Bonjour`.

## 5.6 Références

- Source : diapositives 29–54.
- Chapitres liés : 4 (JVM/JDK), 15 (classe/objet/packages).
- Exercices liés : TD1 Ex.1, Ex.2, Ex.7 ; TD2 Ex.1.
