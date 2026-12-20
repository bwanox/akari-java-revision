# Chapitre 20 — Génériques et collections (diapositives 248–271)

**Diapositives 248–271** · résumé mobile · source détaillée : `akari-java-v2-docs/cours/20-generiques-collections.md`

> **Lecture** : le texte vient des diapositives dépouillées. Les mentions **Correction**, **Nuance** ou **Proposition** signalent un écart ou un ajout par rapport au support ; ils sont regroupés dans la section dédiée. Les images non examinées ne sont pas décrites.

## L'essentiel (synthèse de la source)

- Génériques : `class Boite<T> { T contenu; }` ; `List<String> noms = new ArrayList<>();`.
- Les génériques sont contrôlés à la compilation puis **effacés** (*type erasure*) : pas de `new T()`, pas de `instanceof T`, pas de tableau générique.
- `List` : ordre et doublons ; `Set` : unicité ; `Map` : clé → valeur ; `Queue` : file ; `Deque` : file double.
- Choisir selon le besoin : `ArrayList` (accès par index), `LinkedList` (insertions/suppressions fréquentes aux extrémités), `HashSet` (unicité rapide), `TreeSet` (tri), `HashMap` (association rapide), `LinkedHashMap` (ordre d'insertion).
- `equals`/`hashCode` sont essentiels pour `HashSet` et `HashMap`.

## Corrections, nuances et ajouts

- **Correction (diapo 263) : méthodes de `Stack`.** Le support écrit « push(), peek(), push() ». Les méthodes principales sont `push(E)`, `pop()` (retire et renvoie le sommet), `peek()` (renvoie sans retirer), `empty()`, `search(Object)`. `Stack` est une classe historique ; `Deque`/`ArrayDeque` est généralement préférée.
- **Correction (diapo 255/266) : `Set` « non ordonné » et valeurs nulles.** - `HashSet` n'a pas d'ordre garanti et accepte au plus un `null` ; - `LinkedHashSet` maintient l'ordre d'insertion ; - `TreeSet` est trié et **refuse** `null` (avec l'ordre naturel). Le support généralise « non ordonné » et « au plus une valeur nulle » à tout `Set`, ce qui est inexact.
- **Correction (diapo 265) : `Queue` n'est pas toujours FIFO.** L'interface `Queue` définit des opérations d'insertion/extraction, mais `PriorityQueue` extrait selon la priorité (tas binaire), pas selon l'ordre d'arrivée. `ArrayDeque`/`LinkedList` se comportent en FIFO si on utilise `offer`/`poll`.
- **Nuance (diapo 259) : `LinkedList` implémente `List` et `Deque`.** Le support dit « implémente l'interface Collection » ; c'est vrai mais imprécis : `LinkedList` implémente `List`, `Deque`, `Cloneable`, `Serializable`.
- **Nuance (diapo 267) : `Map` n'est pas une `Collection`.** `Map` ne hérite pas de l'interface `Collection` ; c'est une famille distincte du framework (paires clé/valeur). `HashMap` accepte une clé `null` et des valeurs `null` ; `TreeMap` refuse les clés `null`.
- **Nuance (diapo 269) : complexité.** - `ArrayList` : accès O(1), insertion/suppression au milieu O(n) ; - `LinkedList` : accès O(n), insertion/suppression aux extrémités O(1) ; - `HashSet`/`HashMap` : opérations en moyenne O(1) ; `TreeSet`/`TreeMap` : O(log n).
- **Précision : génériques et primitifs.** `List<int>` est interdit ; utiliser `List<Integer>` (autoboxing). Attention aux performances et aux comparaisons `==` sur les `Integer` (mise en cache de -128 à 127).
- 3 autre(s) point(s) de correction sont détaillés dans la fiche source.

## Syntaxe et exemples (blocs de code de la fiche)

### Bloc 1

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

## Source et couverture

- **Source** : diapositives 248–271 du PPTX.
- **Non examiné** : 248, 250, 251, 253, 256, 258, 260, 262, 264, 268, 270, 271 (diapositives essentiellement visuelles, contenu non transcrit).
- **Fiche détaillée** : `akari-java-v2-docs/cours/20-generiques-collections.md` ; matrice complète : `akari-java-v2-docs/couverture/MATRICE_COUVERTURE.md`.
- **Fidélité** : résumé du texte extrait ; aucune image n'est décrite ni inventée.
