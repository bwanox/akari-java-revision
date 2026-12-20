# Chapitre 20 — Génériques et collections (diapositives 248–271)

> **Source** : diapositives 248 à 271 (la 271 est une page de transition « Travaux dirigés »).
> **Statut** : texte extrait ; exemples et tableaux des diapositives 250–253, 256, 258, 260, 262, 264, 268 et 270 **non examinés**.

## 20.1 Ce que dit la source

### Génériques
- **Diapo 249** : méthodes et classes génériques permettent d'écrire une déclaration pour un ensemble de types ; exemple : une méthode générique de tri utilisable avec `Integer[]`, `Double[]`, `String[]`.
- **Diapo 250** : conventions de nommage des paramètres de type (image/tableau).
- **Diapo 252** :
  - une méthode générique déclare ses paramètres de type entre chevrons avant le type de retour ;
  - les paramètres de type ne peuvent représenter que des **types de référence**, pas les primitifs (`int`, `double`, `char`).
- **Diapo 253** : exemple (image).

### Collections
- **Diapo 254** : le framework Collection fournit une architecture pour stocker et manipuler un groupe d'objets : recherche, tri, insertion, suppression. Interfaces : `Set`, `List`, `Queue`, `Deque` ; classes : `ArrayList`, `Vector`, `LinkedList`, `PriorityQueue`, `HashSet`, `LinkedHashSet`, `TreeSet`.
- **Diapo 255** : quatre familles :
  - `List` : ordonnée, accepte les doublons ;
  - `Set` : non ordonnée par défaut, pas de doublons ;
  - `Map` : paires clé/valeur ;
  - `Queue` et `Deque` : éléments stockés dans un ordre avant extraction.
- **Diapo 256** : « Collection » + une image. **Inspection visuelle** : `image398.png` associée à cette diapositive est un **tableau des méthodes de Collection**, et non une hiérarchie de classes.
- **Diapo 257** : `List` (ordonnée, doublons, accès positionnel), implémentée par `ArrayList`, `LinkedList`, `Vector`, `Stack` ; `ArrayList` utilise un tableau dynamique, préserve l'ordre d'insertion, non synchronisée, accès aléatoire.
- **Diapo 258** : exemple `ArrayList` (image).
- **Diapo 259** : `LinkedList` : liste doublement liée, doublons, ordre d'insertion, non synchronisée, manipulation rapide.
- **Diapo 260** : exemple `LinkedList` (image).
- **Diapo 261** : `Vector` : tableau dynamique, similaire à `ArrayList`, synchronisé, nombreuses méthodes hors du framework.
- **Diapo 262** : exemple `Vector` (image).
- **Diapo 263** : `Stack` : sous-classe de `Vector`, structure LIFO (pile), méthodes `push()`, `peek()`, `pop()`.
- **Diapo 264** : exemple `Stack` (image).
- **Diapo 265** : `Queue` : ordre FIFO (premier entré, premier sorti) ; classes `PriorityQueue`, `Deque`, `ArrayDeque` ; `PriorityQueue` traite selon la priorité et n'accepte pas de valeurs nulles.
- **Diapo 266** : `Set` : éléments non ordonnés, pas de doublons, au plus une valeur nulle ; implémenté par `HashSet`, `LinkedHashSet`, `TreeSet`.
- **Diapo 267** : `Map` : mappe des clés à des valeurs, pas de clés en double, une valeur par clé.
- **Diapo 268** : exemple `Map` (image).
- **Diapo 269** : quand utiliser `List`, `Set`, `Map` : `Set` pour éviter les doublons ; `List`/`ArrayList` pour les recherches par index et l'ordre d'insertion ; `Map` pour les paires clé/valeur.
- **Diapo 270** : exemple (image).
- **Diapo 271** : transition TD.

## 20.2 Points clés à retenir

- Génériques : `class Boite<T> { T contenu; }` ; `List<String> noms = new ArrayList<>();`.
- Les génériques sont contrôlés à la compilation puis **effacés** (*type erasure*) : pas de `new T()`, pas de `instanceof T`, pas de tableau générique.
- `List` : ordre et doublons ; `Set` : unicité ; `Map` : clé → valeur ; `Queue` : file ; `Deque` : file double.
- Choisir selon le besoin : `ArrayList` (accès par index), `LinkedList` (insertions/suppressions fréquentes aux extrémités), `HashSet` (unicité rapide), `TreeSet` (tri), `HashMap` (association rapide), `LinkedHashMap` (ordre d'insertion).
- `equals`/`hashCode` sont essentiels pour `HashSet` et `HashMap`.

## 20.3 Corrections et nuances

**Correction (diapo 263) : méthodes de `Stack`.**
Le support écrit « push(), peek(), push() ». Les méthodes principales sont `push(E)`, `pop()` (retire et renvoie le sommet), `peek()` (renvoie sans retirer), `empty()`, `search(Object)`. `Stack` est une classe historique ; `Deque`/`ArrayDeque` est généralement préférée.

**Correction (diapo 255/266) : `Set` « non ordonné » et valeurs nulles.**
- `HashSet` n'a pas d'ordre garanti et accepte au plus un `null` ;
- `LinkedHashSet` maintient l'ordre d'insertion ;
- `TreeSet` est trié et **refuse** `null` (avec l'ordre naturel).
Le support généralise « non ordonné » et « au plus une valeur nulle » à tout `Set`, ce qui est inexact.

**Correction (diapo 265) : `Queue` n'est pas toujours FIFO.**
L'interface `Queue` définit des opérations d'insertion/extraction, mais `PriorityQueue` extrait selon la priorité (tas binaire), pas selon l'ordre d'arrivée. `ArrayDeque`/`LinkedList` se comportent en FIFO si on utilise `offer`/`poll`.

**Nuance (diapo 259) : `LinkedList` implémente `List` et `Deque`.**
Le support dit « implémente l'interface Collection » ; c'est vrai mais imprécis : `LinkedList` implémente `List`, `Deque`, `Cloneable`, `Serializable`.

**Nuance (diapo 267) : `Map` n'est pas une `Collection`.**
`Map` ne hérite pas de l'interface `Collection` ; c'est une famille distincte du framework (paires clé/valeur). `HashMap` accepte une clé `null` et des valeurs `null` ; `TreeMap` refuse les clés `null`.

**Nuance (diapo 269) : complexité.**
- `ArrayList` : accès O(1), insertion/suppression au milieu O(n) ;
- `LinkedList` : accès O(n), insertion/suppression aux extrémités O(1) ;
- `HashSet`/`HashMap` : opérations en moyenne O(1) ; `TreeSet`/`TreeMap` : O(log n).

**Précision : génériques et primitifs.**
`List<int>` est interdit ; utiliser `List<Integer>` (autoboxing). Attention aux performances et aux comparaisons `==` sur les `Integer` (mise en cache de -128 à 127).

**Précision : `Collections` vs `Collection`.**
`Collection` est l'interface racine ; `Collections` (avec un s) est une classe utilitaire (`sort`, `reverse`, `unmodifiableList`…).

**Précision : `Arrays.asList` et les tableaux.** Voir chapitre 11.

**Proposition (hors source) : exemple exécutable.**
```java
import java.util.*;

public class CollectionsDemo {
    public static void main(String[] args) {
        List<String> l = new ArrayList<>(List.of("b", "a", "b"));
        Collections.sort(l);
        System.out.println(l); // [a, b, b]
        Set<String> s = new LinkedHashSet<>(l);
        System.out.println(s); // [a, b]
        Map<String, Integer> m = new HashMap<>();
        for (String x : s) m.put(x, m.getOrDefault(x, 0) + 1);
        System.out.println(m); // {a=1, b=2}
        Deque<Integer> pile = new ArrayDeque<>();
        pile.push(1); pile.push(2);
        System.out.println(pile.pop()); // 2
    }
}
```

## 20.4 Diapositives visuelles non examinées

- **Diapo 248** : page de section.
- **Diapos 250, 251, 253** : exemples de méthodes/classes génériques.
- **Diapo 256** : tableau des méthodes de `Collection` (connu par inspection visuelle, non transcrit ligne à ligne).
- **Diapos 258, 260, 262, 264, 268, 270** : exemples de code `ArrayList`, `LinkedList`, `Vector`, `Stack`, `Map`.
- **Diapo 271** : transition TD.

## 20.5 Références

- Source : diapositives 248–271.
- Chapitres liés : 7 (types), 11 (tableaux), 16 (equals/hashCode), 18 (classes internes).
- Exercices liés : TD2 Ex.2 (`Cours<T>` + collection), TD2 Ex.3 (`ArrayList<Integer>`), TD2 Ex.4 (`HashMap<String, ArrayList<Livre>>`), TD1 Ex.10 (analyse de fichiers).
