# Chapitre 13 — Chaînes, dates et fichiers (diapositives 136–158)

**Diapositives 136–158** · résumé mobile · source détaillée : `akari-java-v2-docs/cours/13-chaines-dates-fichiers.md`

> **Lecture** : le texte vient des diapositives dépouillées. Les mentions **Correction**, **Nuance** ou **Proposition** signalent un écart ou un ajout par rapport au support ; ils sont regroupés dans la section dédiée. Les images non examinées ne sont pas décrites.

## L'essentiel (synthèse de la source)

- `String` est **immuable** : toute « modification » crée un nouvel objet.
- `StringBuilder` est **mutable** et non synchronisé ; `StringBuffer` est synchronisé (plus lent).
- `equals` compare le contenu, `==` compare les références.
- `java.util.Date` est **historique** ; `java.time` (`LocalDate`, `LocalDateTime`, `DateTimeFormatter`) est l'API moderne depuis Java 8.
- Pour les fichiers texte : `FileReader`/`FileWriter`, `BufferedReader`/`PrintWriter` ; pour les fichiers binaires : `FileInputStream`/`FileOutputStream`.
- Toujours fermer les flux (try-with-resources) et gérer `IOException`.

## Corrections, nuances et ajouts

- **Correction (diapo 137) : « une chaîne est un tableau de caractères ».** C'est une simplification. `String` est un **objet immuable** encapsulant une séquence de caractères ; son implémentation interne (tableau de `byte` ou de `char`) n'est pas accessible. On n'écrit pas `s[i]` en Java : on utilise `charAt(i)`.
- **Correction (diapo 139) : noms de méthodes.** `lenght()` est une faute : la méthode est `length()`. `indexof()` doit s'écrire `indexOf()` (camelCase).
- **Précision (diapo 139) : `compareTo`.** `compareTo` renvoie un entier négatif, nul ou positif selon l'ordre lexicographique ; `equals` renvoie un booléen. Ne pas confondre avec `==`.
- **Précision (diapos 141–142) : Text Blocks.** Les blocs de texte ont été standardisés en **Java 15** (aperçu en 13 et 14). Le support est postérieur à sa date initiale (2018-2019). L'indentation est normalisée selon l'indentation minimale.
- **Nuance (diapo 143) : `+` dans une boucle.** La concaténation avec `+` dans une boucle peut être quadratique. Le compilateur transforme `a + b` en `StringBuilder` pour une expression simple, mais pas à travers les itérations. Utiliser explicitement `StringBuilder`.
- **Correction (diapos 146–151) : `Date` est dépréciée.** `java.util.Date` est mutable, non thread-safe et ambiguë (date + heure, fuseau implicite). `SimpleDateFormat` n'est pas thread-safe. Depuis Java 8 : (code : bloc 1) `Date` reste utile pour les anciennes API ; `java.time` doit être préféré.
- **Précision (diapos 152–156) : `FileInputStream`/`FileOutputStream`.** Ce sont des flux **binaires** : pour du texte, préférer `FileReader`/`BufferedReader` et `FileWriter`/`PrintWriter` (encodage explicite). `try-with-resources` ferme automatiquement : (code : bloc 2) Une erreur de fichier lève `FileNotFoundException` (sous-classe d'`IOException`) : exception **vérifiée**, à capturer ou propager.
- 1 autre(s) point(s) de correction sont détaillés dans la fiche source.

## Syntaxe et exemples (blocs de code de la fiche)

### Bloc 1

```java
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

LocalDate d = LocalDate.now();
String s = d.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
```

### Bloc 2

```java
try (var in = new FileInputStream("f.bin")) {
    // ...
} catch (java.io.IOException e) {
    e.printStackTrace();
}
```

## Source et couverture

- **Source** : diapositives 136–158 du PPTX.
- **Non examiné** : 136, 140, 142, 149, 150, 151, 155, 156, 157, 158 (diapositives essentiellement visuelles, contenu non transcrit).
- **Fiche détaillée** : `akari-java-v2-docs/cours/13-chaines-dates-fichiers.md` ; matrice complète : `akari-java-v2-docs/couverture/MATRICE_COUVERTURE.md`.
- **Fidélité** : résumé du texte extrait ; aucune image n'est décrite ni inventée.
