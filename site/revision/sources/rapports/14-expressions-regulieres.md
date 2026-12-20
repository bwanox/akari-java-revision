# Chapitre 14 — Expressions régulières (diapositives 159–165)

> **Source** : diapositives 159 à 165.
> **Statut** : texte extrait ; planches de motifs des diapositives 161, 164 et 165 **non examinées**.

## 14.1 Ce que dit la source

- **Diapo 160** :
  - une **expression régulière** (*regex*) décrit avec des motifs un ensemble de chaînes possibles ;
  - `String.matches` prend une regex en paramètre et renvoie `true` si la chaîne y est conforme ;
  - les regex peuvent contenir des **classes de caractères** ;
  - `String.split` découpe une chaîne en tableau selon un séparateur décrit par une regex.
- **Diapo 161** : table des motifs (image).
- **Diapo 162** :
  - `String.replaceFirst` remplace la première occurrence d'une séquence décrite par une regex ;
  - `String.replaceAll` remplace toutes les occurrences ;
  - `String.split` découpe selon une regex.
- **Diapo 163** :
  - `Pattern` est la représentation **compilée** d'une regex ;
  - après compilation, on crée un `Matcher` ; toutes les opérations ultérieures passent par lui.
- **Diapos 164–165** : exemples et motifs (images).

## 14.2 Points clés à retenir

- `matches` teste la chaîne **entière** ; pour chercher un motif à l'intérieur, utiliser `find()` ou ajouter `.*`.
- En Java, un antislash de regex doit être échappé dans la chaîne : `"\\d+"` pour `\d+`.
- Métacaractères usuels : `.` (n'importe quel caractère sauf retour ligne), `\d` (chiffre), `\w` (mot), `\s` (espace), `*` (0+), `+` (1+), `?` (0 ou 1), `{m,n}` (répétition), `^`/`$` (ancres), `[abc]`, `(…)` (groupe), `|` (alternative).
- `Pattern.compile(regex)` est à réutiliser ; `Pattern` est thread-safe, `Matcher` ne l'est pas.
- `Matcher` : `matches()` (toute la chaîne), `find()` (prochaine occurrence), `group()` (contenu capturé), `replaceAll`.

## 14.3 Corrections et nuances

**Précision : `split` et limites.**
`"a,b,,".split(",")` supprime les chaînes vides en fin de tableau ; utiliser `split(",", -1)` pour les conserver. Le séparateur de `split` est une regex : `split("\\.")` pour un point littéral, `split("\\s+")` pour un ou plusieurs espaces.

**Précision : performance et sécurité.**
Certaines regex avec répétitions imbriquées (`(a+)+$`) peuvent provoquer un *catastrophic backtracking* (DoS) sur des entrées longues. Préférer des motifs simples ou des bornes.

**Nuance : `matches` vs `find`.**
```java
"abc123".matches("[a-z]+");      // false : la chaîne entière doit correspondre
"abc123".matches("[a-z]+\\d+");  // true
Pattern.compile("[a-z]+").matcher("abc123").find(); // true
```

**Proposition (hors source) : exemple exécutable.**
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
(Le comportement exact de la regex d'e-mail est simplifié : la spécification RFC 5322 est plus complexe.)

## 14.4 Diapositives visuelles non examinées

- **Diapo 159** : page de section.
- **Diapo 161** : table complète des motifs.
- **Diapo 164** : exemples.
- **Diapo 165** : motifs et exemples.

Aucune ligne de ces tableaux n'est inventée ici.

## 14.5 Références

- Source : diapositives 159–165.
- Chapitre lié : 13 (chaînes).
- Exercices liés : TD1 Ex.3 (regex), TD1 Ex.4 (contrôle de saisie), TD1 Ex.7 (contrôle des montants), TD1 Ex.8–10 (contrôle de saisie), TD2 Ex.5 (login/mot de passe/date).
