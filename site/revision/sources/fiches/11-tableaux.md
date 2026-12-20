# Chapitre 11 — Tableaux et classe `Arrays` (diapositives 114–120)

**Diapositives 114–120** · résumé mobile · source détaillée : `akari-java-v2-docs/cours/11-tableaux.md`

> **Lecture** : le texte vient des diapositives dépouillées. Les mentions **Correction**, **Nuance** ou **Proposition** signalent un écart ou un ajout par rapport au support ; ils sont regroupés dans la section dédiée. Les images non examinées ne sont pas décrites.

## L'essentiel (synthèse de la source)

- Un tableau a une **taille fixe** à la création ; elle est accessible par le champ `length` (pas `length()`).
- Les éléments sont initialisés à leur valeur par défaut (`0`, `false`, `null`…).
- Un accès hors bornes lève `ArrayIndexOutOfBoundsException`.
- `int[] t = {1, 2, 3};` est un raccourci d'initialisation.
- Un tableau d'objets contient des **références** ; copier le tableau copie les références (copie superficielle).
- `int[][]` est un tableau de tableaux : on peut avoir des lignes de tailles différentes (*jagged arrays*).

## Corrections, nuances et ajouts

- **Précision (diapo 118) : `Arrays.asList`.** `Arrays.asList(...)` renvoie une liste de **taille fixe**, adossée au tableau : `add`/`remove` lèvent `UnsupportedOperationException`. Pour une liste modifiable : `new ArrayList<>(Arrays.asList(...))`.
- **Précision (diapo 118) : `binarySearch`.** La recherche dichotomique exige un tableau **trié au préalable** ; sinon le résultat est indéfini. `sort` et `binarySearch` s'appuient sur l'ordre naturel (`Comparable`) ou un `Comparator`.
- **Précision (diapo 118) : `toString`.** `Arrays.toString` ne fonctionne que pour les tableaux à une dimension ; pour un tableau 2D, utiliser `Arrays.deepToString`.
- **Précision (diapo 119) : `System.arraycopy`.** La copie est **superficielle** et les zones source/destination peuvent se chevaucher (la méthode gère ce cas). Les types doivent être compatibles, sinon `ArrayStoreException` ou `ArrayIndexOutOfBoundsException`.
- **Nuance (diapo 114) :** la syntaxe `type Name[]` (crochets après le nom) est aussi acceptée, mais `type[] Name` est la convention recommandée.
- **Proposition (hors source) : exemple exécutable.** (code : bloc 2)

## Syntaxe et exemples (blocs de code de la fiche)

### Bloc 1

```java
  type[] Name = new type[taille];
  
```

### Bloc 2

```java
import java.util.Arrays;

public class Tableaux {
    public static void main(String[] args) {
        int[] t = {3, 1, 2};
        Arrays.sort(t);
        System.out.println(Arrays.toString(t)); // [1, 2, 3]
        int[][] m = {{1, 2}, {3}};
        System.out.println(Arrays.deepToString(m)); // [[1, 2], [3]]
        int[] copie = Arrays.copyOf(t, t.length);
        System.out.println(t != copie); // true
    }
}
```

## Source et couverture

- **Source** : diapositives 114–120 du PPTX.
- **Non examiné** : 115, 117, 120 (diapositives essentiellement visuelles, contenu non transcrit).
- **Fiche détaillée** : `akari-java-v2-docs/cours/11-tableaux.md` ; matrice complète : `akari-java-v2-docs/couverture/MATRICE_COUVERTURE.md`.
- **Fidélité** : résumé du texte extrait ; aucune image n'est décrite ni inventée.
