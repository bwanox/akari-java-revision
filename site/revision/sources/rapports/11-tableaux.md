# Chapitre 11 — Tableaux et classe `Arrays` (diapositives 114–120)

> **Source** : diapositives 114 à 120.
> **Statut** : texte extrait ; exemples des diapositives 115, 117 et 120 **non examinés**.

## 11.1 Ce que dit la source

- **Diapo 114** : un **tableau** est un conteneur de données du même type.
  ```java
  type[] Name = new type[taille];
  ```
  On déclare le nom et le type des valeurs, puis la taille. L'index commence à **0**.
- **Diapo 115** : exemple (image).
- **Diapo 116** : tableaux multidimensionnels : `int[][] a = new int[3][4];`.
- **Diapo 117** : exemple (image).
- **Diapo 118** : la classe `Arrays` (package `java.util`) fournit :
  - `asList(...)` : lister le contenu ;
  - `fill(...)` : initialiser/remplir ;
  - `binarySearch(...)` : rechercher ;
  - `sort(...)` : trier ;
  - `toString(...)` : convertir en chaîne ;
  - `copyOf(...)`, `copyOfRange(...)` : copier.
- **Diapo 119** : copie : `public static void arraycopy(Object src, int srcPos, Object dest, int destPos, int length)`.
- **Diapo 120** : exemple de copie (image).

## 11.2 Points clés à retenir

- Un tableau a une **taille fixe** à la création ; elle est accessible par le champ `length` (pas `length()`).
- Les éléments sont initialisés à leur valeur par défaut (`0`, `false`, `null`…).
- Un accès hors bornes lève `ArrayIndexOutOfBoundsException`.
- `int[] t = {1, 2, 3};` est un raccourci d'initialisation.
- Un tableau d'objets contient des **références** ; copier le tableau copie les références (copie superficielle).
- `int[][]` est un tableau de tableaux : on peut avoir des lignes de tailles différentes (*jagged arrays*).

## 11.3 Corrections et nuances

**Précision (diapo 118) : `Arrays.asList`.**
`Arrays.asList(...)` renvoie une liste de **taille fixe**, adossée au tableau : `add`/`remove` lèvent `UnsupportedOperationException`. Pour une liste modifiable : `new ArrayList<>(Arrays.asList(...))`.

**Précision (diapo 118) : `binarySearch`.**
La recherche dichotomique exige un tableau **trié au préalable** ; sinon le résultat est indéfini. `sort` et `binarySearch` s'appuient sur l'ordre naturel (`Comparable`) ou un `Comparator`.

**Précision (diapo 118) : `toString`.**
`Arrays.toString` ne fonctionne que pour les tableaux à une dimension ; pour un tableau 2D, utiliser `Arrays.deepToString`.

**Précision (diapo 119) : `System.arraycopy`.**
La copie est **superficielle** et les zones source/destination peuvent se chevaucher (la méthode gère ce cas). Les types doivent être compatibles, sinon `ArrayStoreException` ou `ArrayIndexOutOfBoundsException`.

**Nuance (diapo 114) :** la syntaxe `type Name[]` (crochets après le nom) est aussi acceptée, mais `type[] Name` est la convention recommandée.

**Proposition (hors source) : exemple exécutable.**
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

## 11.4 Diapositives visuelles non examinées

- **Diapo 115** : exemple de déclaration/parcours.
- **Diapo 117** : exemple de tableau 2D.
- **Diapo 120** : exemple de copie.

## 11.5 Références

- Source : diapositives 114–120.
- Chapitre lié : 10 (boucles), 20 (`ArrayList`, collections).
- Exercices liés : TD1 Ex.7 (journal de transactions), TD2 Ex.3 (`ArrayList<Integer>`), TD2 Ex.4 (tri par année).
