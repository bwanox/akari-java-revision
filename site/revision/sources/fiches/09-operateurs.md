# Chapitre 9 — Opérateurs (diapositives 89–98)

**Diapositives 89–98** · résumé mobile · source détaillée : `akari-java-v2-docs/cours/09-operateurs.md`

> **Lecture** : le texte vient des diapositives dépouillées. Les mentions **Correction**, **Nuance** ou **Proposition** signalent un écart ou un ajout par rapport au support ; ils sont regroupés dans la section dédiée. Les images non examinées ne sont pas décrites.

## L'essentiel (synthèse de la source)

- Priorités usuelles : `()` > unaires (`! ++ -- + -`) > `* / %` > `+ -` > comparaisons (`< <= > >= instanceof`) > `== !=` > `&` > `^` > `|` > `&&` > `||` > `?:` > affectations.
- `&&` et `||` sont **court-circuitants** : le second opérande n'est évalué que si nécessaire.
- `&`, `|`, `^` s'appliquent aux booléens **sans** court-circuit et aux entiers bit à bit.
- `++i` incrémente puis renvoie la nouvelle valeur ; `i++` renvoie l'ancienne puis incrémente.
- `/` entre deux entiers effectue une division entière (tronquée vers zéro) ; `%` donne le reste (signe du dividende en Java).
- `==` compare des valeurs pour les primitifs et des **références** pour les objets.

## Corrections, nuances et ajouts

- **Nuance : égalité de nombres flottants.** `0.1 + 0.2 == 0.3` est **faux** en Java. Pour comparer des `double`, utiliser une tolérance (`Math.abs(a - b) < 1e-9`) ou `BigDecimal` pour les calculs exacts (monnaie).
- **Nuance : dépassement d'entiers.** Le dépassement (`Integer.MAX_VALUE + 1`) donne `Integer.MIN_VALUE` sans exception ; les calculs sensibles doivent utiliser `Math.addExact`, `long` ou `BigInteger`.
- **Nuance : opérateur `+` sur les chaînes.** `"a" + 1 + 2` donne `"a12"`, tandis que `1 + 2 + "a"` donne `"3a"` : l'évaluation est associative à gauche et `+` concatène dès qu'un opérande est une `String`.
- **Précision : rotation.** Le support parle de « rotation » ; Java ne possède pas d'opérateur de rotation intégré, mais `Integer.rotateLeft/rotateRight` et `>>>` (décalage non signé) existent. `>>` conserve le signe, `>>>` remplit de zéros.
- **Proposition (hors source) : exemple exécutable.** (code : bloc 1)

## Syntaxe et exemples (blocs de code de la fiche)

### Bloc 1

```java
public class Operateurs {
    public static void main(String[] args) {
        int i = 5;
        System.out.println(i++); // 5
        System.out.println(i);   // 6
        System.out.println(++i); // 7
        System.out.println(7 + 3 * 2); // 13
        System.out.println(0.1 + 0.2 == 0.3); // false
    }
}
```

## Source et couverture

- **Source** : diapositives 89–98 du PPTX.
- **Non examiné** : 90, 91, 92, 93, 96, 97, 98 (diapositives essentiellement visuelles, contenu non transcrit).
- **Fiche détaillée** : `akari-java-v2-docs/cours/09-operateurs.md` ; matrice complète : `akari-java-v2-docs/couverture/MATRICE_COUVERTURE.md`.
- **Fidélité** : résumé du texte extrait ; aucune image n'est décrite ni inventée.
