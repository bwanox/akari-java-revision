# Chapitre 14 — Expressions régulières (diapositives 159–165)

**Diapositives 159–165** · résumé mobile · source détaillée : `akari-java-v2-docs/cours/14-expressions-regulieres.md`

> **Lecture** : le texte vient des diapositives dépouillées. Les mentions **Correction**, **Nuance** ou **Proposition** signalent un écart ou un ajout par rapport au support ; ils sont regroupés dans la section dédiée. Les images non examinées ne sont pas décrites.

## L'essentiel (synthèse de la source)

- `matches` teste la chaîne **entière** ; pour chercher un motif à l'intérieur, utiliser `find()` ou ajouter `.*`.
- En Java, un antislash de regex doit être échappé dans la chaîne : `"\\d+"` pour `\d+`.
- Métacaractères usuels : `.` (n'importe quel caractère sauf retour ligne), `\d` (chiffre), `\w` (mot), `\s` (espace), `*` (0+), `+` (1+), `?` (0 ou 1), `{m,n}` (répétition), `^`/`$` (ancres), `[abc]`, `(…)` (groupe), `|` (alternative).
- `Pattern.compile(regex)` est à réutiliser ; `Pattern` est thread-safe, `Matcher` ne l'est pas.
- `Matcher` : `matches()` (toute la chaîne), `find()` (prochaine occurrence), `group()` (contenu capturé), `replaceAll`.

## Corrections, nuances et ajouts

- **Précision : `split` et limites.** `"a,b,,".split(",")` supprime les chaînes vides en fin de tableau ; utiliser `split(",", -1)` pour les conserver. Le séparateur de `split` est une regex : `split("\\.")` pour un point littéral, `split("\\s+")` pour un ou plusieurs espaces.
- **Précision : performance et sécurité.** Certaines regex avec répétitions imbriquées (`(a+)+$`) peuvent provoquer un *catastrophic backtracking* (DoS) sur des entrées longues. Préférer des motifs simples ou des bornes.
- **Nuance : `matches` vs `find`.** (code : bloc 1)
- **Proposition (hors source) : exemple exécutable.** (code : bloc 2) (Le comportement exact de la regex d'e-mail est simplifié : la spécification RFC 5322 est plus complexe.)

## Syntaxe et exemples (blocs de code de la fiche)

### Bloc 1

```java
"abc123".matches("[a-z]+");      // false : la chaîne entière doit correspondre
"abc123".matches("[a-z]+\\d+");  // true
Pattern.compile("[a-z]+").matcher("abc123").find(); // true
```

### Bloc 2

```java
import java.util.regex.*;

public class RegexDemo {
    public static void main(String[] args) {
        String email = "a.b+c@exemple.tn";
        String regex = "[\\w.+-]+@[\\w-]+\\.[\\w.]+";
        System.out.println(email.matches(regex)); // true
        System.out.println("a,b;c".split("[,;]").length); // 3
        Matcher m = Pattern.compile("(\\d+)").matcher("12 et 34");
        while (m.find()) System.out.println(m.group(1)); // 12 puis 34
    }
}
```

## Source et couverture

- **Source** : diapositives 159–165 du PPTX.
- **Non examiné** : 159, 161, 164, 165 (diapositives essentiellement visuelles, contenu non transcrit).
- **Fiche détaillée** : `akari-java-v2-docs/cours/14-expressions-regulieres.md` ; matrice complète : `akari-java-v2-docs/couverture/MATRICE_COUVERTURE.md`.
- **Fidélité** : résumé du texte extrait ; aucune image n'est décrite ni inventée.
