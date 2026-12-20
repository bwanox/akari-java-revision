# Chapitre 12 — Entrées/sorties et `Scanner` (diapositives 121–135)

> **Source** : diapositives 121 à 135.
> **Statut** : texte extrait ; exemples des diapositives 127–130 et 133–135 **non examinés**.

## 12.1 Ce que dit la source

- **Diapo 122** : les entrées/sorties sont gérées sous forme de **flux** (*streams*) entre le programme et une source/destination (écran, clavier, fichier, mémoire, autre programme). Deux catégories : objets « in » (entrée) et « out » (sortie).
- **Diapo 123** : le package `java.io` regroupe les classes de flux.
  - **flux binaire** : informations codées sur 8 bits (`byte`, `short`, `int`, `long`, `float`, `double`), ex. images, sons ;
  - **flux texte** : informations textuelles codées sur 16 bits, ex. fichiers texte.
- **Diapo 124** : flux standard :
  - `System.in` : entrée clavier, de type `InputStream` ;
  - `System.out` : sortie écran, de type `PrintStream`, sous-classe de `OutputStream` ;
  - `System.err` : messages d'erreur à l'écran.
- **Diapo 125** : `System.out.println()` imprime l'argument dans `System.out` (stdout ou fichier). `System` est une classe `java.lang`, `out` une variable statique de `System`, `println()` une méthode de `java.io.PrintStream`.
- **Diapo 126** : méthodes usuelles de `PrintStream` : `print(...)`, `printf(String format, Object... args)`, `println(...)`.
- **Diapos 127–130** : exemples d'écriture, de construction d'un `PrintStream` « à l'image de `System.out` ».
- **Diapo 131** :
  - `InputStream` est une classe abstraite de `java.io`, mère des flux d'entrée d'octets ;
  - `System.in` est un `InputStream` ;
  - `Scanner` (package `java.util`) lit depuis une source (clavier, fichier) ;
  - méthodes : `next()`, `nextInt()`, `nextDouble()`, `nextFloat()`, `nextShort()`, `nextLong()`, `nextBoolean()`, `nextByte()`…
- **Diapos 132–135** : exemple `Scanner` : étape 1 déclarer l'objet en spécifiant la source ; étape 2 appeler une méthode de lecture.

## 12.2 Points clés à retenir

- `System.out` est déjà un `PrintStream` prêt à l'emploi ; `System.in` est un flux brut, à envelopper (`Scanner`, `BufferedReader`).
- `Scanner` est pratique pour les tokens ; `BufferedReader` est plus rapide pour de gros fichiers texte.
- `nextInt()` ne consomme pas le retour à la ligne : un `nextLine()` suivant peut lire la fin de ligne vide. Mélanger `nextInt()` et `nextLine()` est un piège classique.
- Un flux fichier doit être **fermé** (try-with-resources), sinon fuite de descripteur.
- `printf` utilise des formats (`%d`, `%s`, `%f`, `%.2f`, `%n`).

## 12.3 Corrections et nuances

**Nuance (diapo 123) : « flux texte codé sur 16 bits ».**
Un flux texte manipule des **caractères** (`char`, unité UTF-16), mais les octets écrits dépendent de l'**encodage** du flux (UTF-8 par défaut pour de nombreux API depuis Java 18 ; `FileReader` utilise l'encodage par défaut). La distinction binaire/texte est une distinction de haut niveau : au fond, tout est octet.

**Précision (diapo 124) :** `System.out` est un `PrintStream`, qui est bien une sous-classe de `FilterOutputStream` → `OutputStream`. Le support simplifie.

**Précision (diapo 125) :** `System.out` est un **champ statique** ; `println` est une méthode **surchargée** de `PrintStream`.

**Précision (diapo 131) : `Scanner`.**
- Toujours tester `hasNextInt()` (ou gérer `InputMismatchException`) avant `nextInt()`.
- `next()` lit un token (mot), `nextLine()` lit la ligne entière.
- `Scanner` est `Closeable` ; le fermer ferme la source sous-jacente (attention à ne pas fermer `System.in` trop tôt).
- La locale influence `nextDouble()` : `1,5` avec une locale française, `1.5` avec la locale US.
- `Scanner` est lent pour de gros volumes ; préférer `BufferedReader` ou `Files.readAllLines`.

**Proposition (hors source) : exemple exécutable.**
```java
import java.util.Scanner;

public class Entree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Âge : ");
        if (sc.hasNextInt()) {
            int age = sc.nextInt();
            System.out.printf("Vous avez %d ans%n", age);
        } else {
            System.out.println("Entrée invalide");
        }
        sc.close();
    }
}
```
À exécuter avec une entrée fournie (le TD1 Ex.4 et le TD2 Ex.5 utilisent ce type de saisie).

## 12.4 Diapositives visuelles non examinées

- **Diapo 121** : page de section.
- **Diapos 127–130** : exemples d'écriture/`PrintStream`.
- **Diapos 133–135** : exemples `Scanner` et exécutions console.

## 12.5 Références

- Source : diapositives 121–135.
- Chapitre lié : 13 (fichiers), 14 (regex pour valider les saisies).
- Exercices liés : TD1 Ex.4 (menu + saisie), TD1 Ex.7 (menu, contrôles, fichiers), TD2 Ex.5–7 (saisie GUI, fichiers, base).
