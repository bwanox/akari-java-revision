# Chapitre 5 — IDE Eclipse et premier programme (diapositives 29–54)

**Diapositives 29–54** · résumé mobile · source détaillée : `akari-java-v2-docs/cours/05-ide-eclipse-premier-programme.md`

> **Lecture** : le texte vient des diapositives dépouillées. Les mentions **Correction**, **Nuance** ou **Proposition** signalent un écart ou un ajout par rapport au support ; ils sont regroupés dans la section dédiée. Les images non examinées ne sont pas décrites.

## L'essentiel (synthèse de la source)

- Un fichier `.java` = au plus une classe publique, dont le nom doit correspondre au nom du fichier.
- `javac` compile `.java` → `.class` ; `java` exécute la classe contenant `public static void main(String[] args)`.
- `System.out` est un `PrintStream` ; `System.in` un `InputStream` ; `System.err` un `PrintStream`.
- Eclipse distingue les erreurs de compilation (soulignées) des exceptions d'exécution (console).
- Convention : une classe commence par une majuscule ; un package est en minuscules.

## Corrections, nuances et ajouts

- **Correction (diapo 33) : version d'Eclipse.** Photon (2018) n'est plus la version courante ; Eclipse publie des versions trimestrielles (2026-03, 2026-09…). Le cours doit être lu comme un tutoriel daté.
- **Correction (diapo 42) : définition d'une interface.** Le support décrit une interface comme « un type particulier des classes, qui ne contiennent que les déclarations des variables et méthodes ». C'est incomplet depuis Java 8 : une interface peut avoir des méthodes `default` et `static`, et depuis Java 9 des méthodes `private`. Ses champs sont implicitement `public static final`. Voir chapitre 17.
- **Correction (diapo 54) : « une seule méthode main ».** Une classe peut contenir plusieurs méthodes `main` **surchargées** (par exemple `main(int x)`), tant que la signature est différente. Le point d'entrée de la JVM est exactement : (code : bloc 3) Elle peut aussi être écrite `static public void main(String... args)` (même signature), ou avec `String[]`/`String...`.
- **Précision (diapo 52) :** `main` est `static` parce que la JVM doit l'appeler sans instancier la classe ; `args` contient les arguments passés sur la ligne de commande.
- **Précision (diapo 45) :** `src`/`bin` est l'organisation historique d'Eclipse. Avec Maven ou Gradle, on trouve plutôt `src/main/java` et `target/` ou `build/`.
- **Nuance (diapo 29) :** « Visual Studio » n'est pas un IDE Java au sens strict (extension ou Visual Studio Code avec extensions) ; le support mélange des outils différents.

## Syntaxe et exemples (blocs de code de la fiche)

### Bloc 1

```java
    public static void main(String[] args) {
        System.out.println("Bonjour");
    }
    
```

### Bloc 2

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

### Bloc 3

```java
public static void main(String[] args)
```

### Bloc 4

```java
public class Bonjour {
    public static void main(String[] args) {
        System.out.println("Bonjour");
    }
}
```

## Source et couverture

- **Source** : diapositives 29–54 du PPTX.
- **Non examiné** : 30, 31, 32, 35, 38, 39, 40, 43, 44, 46, 48, 50, 51, 53 (diapositives essentiellement visuelles, contenu non transcrit).
- **Fiche détaillée** : `akari-java-v2-docs/cours/05-ide-eclipse-premier-programme.md` ; matrice complète : `akari-java-v2-docs/couverture/MATRICE_COUVERTURE.md`.
- **Fidélité** : résumé du texte extrait ; aucune image n'est décrite ni inventée.
