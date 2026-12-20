# Chapitre 13 — Chaînes, dates et fichiers (diapositives 136–158)

> **Source** : diapositives 136 à 158 (la 158 est une page de transition « Travaux dirigés »).
> **Statut** : texte extrait ; exemples des diapositives 140, 142, 149–151 et 155–157 **non examinés**.

## 13.1 Ce que dit la source

### Chaînes
- **Diapo 137** : une chaîne est « un tableau de caractères » ; en Java, `String`, `StringBuffer`, `StringBuilder` ; opérations : longueur, concaténation, comparaison, sous-chaîne, conversion, recherche.
- **Diapo 138** : `String` s'instancie explicitement ou non : `String s = "Hello world!";` ou `String s = new String("Hello world!");`.
- **Diapo 139** :
  - longueur : `length()` ;
  - concaténation : `concat()` ou `+` ;
  - comparaison : `compareTo()`, `equals()` ;
  - sous-chaîne : `substring()` ;
  - conversion de casse : `toLowerCase()`, `toUpperCase()` ; vers `String` : `toString()` ;
  - recherche : `indexOf()`, `lastIndexOf()`.
- **Diapo 140** : exemples (image).
- **Diapos 141–142** : **Text Blocks** : chaînes multi-lignes délimitées par `"""` ; exemple d'utilisation pour une requête SQL.
- **Diapo 143** : concaténation avec `+` non optimisée.
- **Diapo 144** : `StringBuilder` : concaténation optimisée, `append(...)` ; allocation d'un bloc mémoire.
- **Diapo 145** : formatage : `System.out.printf` (affichage direct) ou `String.format` (retourne une `String`).

### Dates
- **Diapos 146–151** : classe `Date` : conversion, comparaison, formatage, etc. ; méthode `toString` par défaut peu lisible ; exemples.

### Fichiers
- **Diapos 152–156** : flux `InputStream`/`OutputStream` pour les fichiers ; `FileInputStream` (objet « in ») et `FileOutputStream` (objet « out ») ; méthodes de traitement ; exemples.
- **Diapo 157** : exemple combinant chaînes, date et fichier pour créer un listing.
- **Diapo 158** : transition « Travaux dirigés ».

## 13.2 Points clés à retenir

- `String` est **immuable** : toute « modification » crée un nouvel objet.
- `StringBuilder` est **mutable** et non synchronisé ; `StringBuffer` est synchronisé (plus lent).
- `equals` compare le contenu, `==` compare les références.
- `java.util.Date` est **historique** ; `java.time` (`LocalDate`, `LocalDateTime`, `DateTimeFormatter`) est l'API moderne depuis Java 8.
- Pour les fichiers texte : `FileReader`/`FileWriter`, `BufferedReader`/`PrintWriter` ; pour les fichiers binaires : `FileInputStream`/`FileOutputStream`.
- Toujours fermer les flux (try-with-resources) et gérer `IOException`.

## 13.3 Corrections et nuances

**Correction (diapo 137) : « une chaîne est un tableau de caractères ».**
C'est une simplification. `String` est un **objet immuable** encapsulant une séquence de caractères ; son implémentation interne (tableau de `byte` ou de `char`) n'est pas accessible. On n'écrit pas `s[i]` en Java : on utilise `charAt(i)`.

**Correction (diapo 139) : noms de méthodes.**
`lenght()` est une faute : la méthode est `length()`. `indexof()` doit s'écrire `indexOf()` (camelCase).

**Précision (diapo 139) : `compareTo`.**
`compareTo` renvoie un entier négatif, nul ou positif selon l'ordre lexicographique ; `equals` renvoie un booléen. Ne pas confondre avec `==`.

**Précision (diapos 141–142) : Text Blocks.**
Les blocs de texte ont été standardisés en **Java 15** (aperçu en 13 et 14). Le support est postérieur à sa date initiale (2018-2019). L'indentation est normalisée selon l'indentation minimale.

**Nuance (diapo 143) : `+` dans une boucle.**
La concaténation avec `+` dans une boucle peut être quadratique. Le compilateur transforme `a + b` en `StringBuilder` pour une expression simple, mais pas à travers les itérations. Utiliser explicitement `StringBuilder`.

**Correction (diapos 146–151) : `Date` est dépréciée.**
`java.util.Date` est mutable, non thread-safe et ambiguë (date + heure, fuseau implicite). `SimpleDateFormat` n'est pas thread-safe. Depuis Java 8 :
```java
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

LocalDate d = LocalDate.now();
String s = d.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
```
`Date` reste utile pour les anciennes API ; `java.time` doit être préféré.

**Précision (diapos 152–156) : `FileInputStream`/`FileOutputStream`.**
Ce sont des flux **binaires** : pour du texte, préférer `FileReader`/`BufferedReader` et `FileWriter`/`PrintWriter` (encodage explicite). `try-with-resources` ferme automatiquement :
```java
try (var in = new FileInputStream("f.bin")) {
    // ...
} catch (java.io.IOException e) {
    e.printStackTrace();
}
```
Une erreur de fichier lève `FileNotFoundException` (sous-classe d'`IOException`) : exception **vérifiée**, à capturer ou propager.

**Nuance (diapo 157) :** l'exemple de listing est une image ; impossible de vérifier son code ici. Voir TD1 Ex.4 et Ex.7 pour des implémentations proposées.

## 13.4 Diapositives visuelles non examinées

- **Diapo 136** : page de section.
- **Diapo 140** : exemples de méthodes `String`.
- **Diapo 142** : Text Block SQL.
- **Diapos 149–151** : exemples `Date`.
- **Diapos 155–156** : exemples fichiers.
- **Diapo 157** : listing combiné.
- **Diapo 158** : page « Travaux dirigés » (logo).

## 13.5 Références

- Source : diapositives 136–158.
- Chapitres liés : 12 (E/S), 14 (regex), 19 (exceptions).
- Exercices liés : TD1 Ex.4 (log, dates, fichiers), TD1 Ex.7 (journal de transactions), TD2 Ex.5 (fichiers/BD).
