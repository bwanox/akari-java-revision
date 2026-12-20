# Chapitre 12 — Entrées/sorties et `Scanner` (diapositives 121–135)

**Diapositives 121–135** · résumé mobile · source détaillée : `akari-java-v2-docs/cours/12-entrees-sorties.md`

> **Lecture** : le texte vient des diapositives dépouillées. Les mentions **Correction**, **Nuance** ou **Proposition** signalent un écart ou un ajout par rapport au support ; ils sont regroupés dans la section dédiée. Les images non examinées ne sont pas décrites.

## L'essentiel (synthèse de la source)

- `System.out` est déjà un `PrintStream` prêt à l'emploi ; `System.in` est un flux brut, à envelopper (`Scanner`, `BufferedReader`).
- `Scanner` est pratique pour les tokens ; `BufferedReader` est plus rapide pour de gros fichiers texte.
- `nextInt()` ne consomme pas le retour à la ligne : un `nextLine()` suivant peut lire la fin de ligne vide. Mélanger `nextInt()` et `nextLine()` est un piège classique.
- Un flux fichier doit être **fermé** (try-with-resources), sinon fuite de descripteur.
- `printf` utilise des formats (`%d`, `%s`, `%f`, `%.2f`, `%n`).

## Corrections, nuances et ajouts

- **Nuance (diapo 123) : « flux texte codé sur 16 bits ».** Un flux texte manipule des **caractères** (`char`, unité UTF-16), mais les octets écrits dépendent de l'**encodage** du flux (UTF-8 par défaut pour de nombreux API depuis Java 18 ; `FileReader` utilise l'encodage par défaut). La distinction binaire/texte est une distinction de haut niveau : au fond, tout est octet.
- **Précision (diapo 124) :** `System.out` est un `PrintStream`, qui est bien une sous-classe de `FilterOutputStream` → `OutputStream`. Le support simplifie.
- **Précision (diapo 125) :** `System.out` est un **champ statique** ; `println` est une méthode **surchargée** de `PrintStream`.
- **Précision (diapo 131) : `Scanner`.** - Toujours tester `hasNextInt()` (ou gérer `InputMismatchException`) avant `nextInt()`. - `next()` lit un token (mot), `nextLine()` lit la ligne entière. - `Scanner` est `Closeable` ; le fermer ferme la source sous-jacente (attention à ne pas fermer `System.in` trop tôt). - La locale influence `nextDouble()` : `1,5` avec une locale française, `1.5` avec la locale US. Suite dans la fiche détaillée.
- **Proposition (hors source) : exemple exécutable.** (code : bloc 1) À exécuter avec une entrée fournie (le TD1 Ex.4 et le TD2 Ex.5 utilisent ce type de saisie).

## Syntaxe et exemples (blocs de code de la fiche)

### Bloc 1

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

## Source et couverture

- **Source** : diapositives 121–135 du PPTX.
- **Non examiné** : 121, 127, 128, 129, 130, 133, 134, 135 (diapositives essentiellement visuelles, contenu non transcrit).
- **Fiche détaillée** : `akari-java-v2-docs/cours/12-entrees-sorties.md` ; matrice complète : `akari-java-v2-docs/couverture/MATRICE_COUVERTURE.md`.
- **Fidélité** : résumé du texte extrait ; aucune image n'est décrite ni inventée.
