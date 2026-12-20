# Chapitre 9 — Opérateurs (diapositives 89–98)

> **Source** : diapositives 89 à 98.
> **Statut** : texte extrait ; l'essentiel des tableaux et exemples est visuel (diapositives 90–93, 96–98) et **non examiné**.

## 9.1 Ce que dit la source

- **Diapo 89** : une opération est l'application d'un **opérateur** à des **opérandes** (`9 + 12` : `9` et `12` opérandes, `+` opérateur). Catégories :
  - arithmétiques ;
  - d'assignation ;
  - logiques et de comparaison ;
  - d'incrémentation ;
  - bit à bit.
- **Diapo 90** : opérations arithmétique et d'assignation (tableaux en image).
- **Diapo 91** : incrémentation et opérations logiques (tableaux en image).
- **Diapo 92** : opérations de comparaison (tableau en image).
- **Diapo 93** : opérations bit à bit et rotation (tableau en image).
- **Diapo 94** : opérateur conditionnel ternaire `(expression) ? valeurSiVrai : valeurSiFaux`.
- **Diapo 95** : priorité des opérations : `x = 7 + 3 * 2` vaut `13` (la multiplication est prioritaire).
- **Diapos 96–98** : exemples (images).

## 9.2 Points clés à retenir

- Priorités usuelles : `()` > unaires (`! ++ -- + -`) > `* / %` > `+ -` > comparaisons (`< <= > >= instanceof`) > `== !=` > `&` > `^` > `|` > `&&` > `||` > `?:` > affectations.
- `&&` et `||` sont **court-circuitants** : le second opérande n'est évalué que si nécessaire.
- `&`, `|`, `^` s'appliquent aux booléens **sans** court-circuit et aux entiers bit à bit.
- `++i` incrémente puis renvoie la nouvelle valeur ; `i++` renvoie l'ancienne puis incrémente.
- `/` entre deux entiers effectue une division entière (tronquée vers zéro) ; `%` donne le reste (signe du dividende en Java).
- `==` compare des valeurs pour les primitifs et des **références** pour les objets.

## 9.3 Corrections et nuances

**Nuance : égalité de nombres flottants.**
`0.1 + 0.2 == 0.3` est **faux** en Java. Pour comparer des `double`, utiliser une tolérance (`Math.abs(a - b) < 1e-9`) ou `BigDecimal` pour les calculs exacts (monnaie).

**Nuance : dépassement d'entiers.**
Le dépassement (`Integer.MAX_VALUE + 1`) donne `Integer.MIN_VALUE` sans exception ; les calculs sensibles doivent utiliser `Math.addExact`, `long` ou `BigInteger`.

**Nuance : opérateur `+` sur les chaînes.**
`"a" + 1 + 2` donne `"a12"`, tandis que `1 + 2 + "a"` donne `"3a"` : l'évaluation est associative à gauche et `+` concatène dès qu'un opérande est une `String`.

**Précision : rotation.**
Le support parle de « rotation » ; Java ne possède pas d'opérateur de rotation intégré, mais `Integer.rotateLeft/rotateRight` et `>>>` (décalage non signé) existent. `>>` conserve le signe, `>>>` remplit de zéros.

**Proposition (hors source) : exemple exécutable.**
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

## 9.4 Diapositives visuelles non examinées

- **Diapos 90–93** : tableaux complets des opérateurs **non examinés**.
- **Diapos 96–98** : exemples de calculs **non examinés**.

## 9.5 Références

- Source : diapositives 89–98.
- Chapitre lié : 10 (structures de contrôle utilisent ces opérateurs).
