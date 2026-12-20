# Chapitre 19 — Exceptions (diapositives 232–246)

**Diapositives 232–246** · résumé mobile · source détaillée : `akari-java-v2-docs/cours/19-exceptions.md`

> **Lecture** : le texte vient des diapositives dépouillées. Les mentions **Correction**, **Nuance** ou **Proposition** signalent un écart ou un ajout par rapport au support ; ils sont regroupés dans la section dédiée. Les images non examinées ne sont pas décrites.

## L'essentiel (synthèse de la source)

- Hiérarchie : `Throwable` → `Error` / `Exception` ; `Exception` → `RuntimeException` (non vérifiée) et exceptions vérifiées.
- **Vérifiées** (*checked*) : doivent être capturées ou déclarées (`throws`), ex. `IOException`, `SQLException`.
- **Non vérifiées** (*unchecked*) : `RuntimeException` et ses sous-classes, ex. `NullPointerException`, `ArrayIndexOutOfBoundsException`, `ArithmeticException`, `IllegalArgumentException` ; `Error` (ex. `OutOfMemoryError`) est en général irrécupérable.
- `try` / `catch` / `finally`, `throw`, `throws`.
- `try-with-resources` (Java 7+) ferme automatiquement les ressources `AutoCloseable`.
- Un `catch` doit aller du plus spécifique au plus général.

## Corrections, nuances et ajouts

- **Correction (diapo 233) : « erreur de manipulation des pointeurs ».** Java n'a pas de pointeurs explicites. L'équivalent est `NullPointerException` (référence `null`). Le support garde un vocabulaire C/C++.
- **Précision (diapo 242) : vérifiée vs non vérifiée.** Le support dit que les exceptions se produisent « pendant l'exécution et la compilation ». Suite dans la fiche détaillée.
- **Précision (diapo 245) : `finally`.** `finally` s'exécute même après un `return` dans `try` ou `catch` (et peut écraser la valeur de retour !), sauf `System.exit()` ou arrêt brutal de la JVM. `try-with-resources` est souvent préférable pour les ressources.
- **Complément (hors source) : `try-with-resources`.** (code : bloc 1)
- **Complément (hors source) : multi-catch (Java 7).** (code : bloc 2)
- **Précision (diapo 239) : ordre des `catch`.** `catch (Exception e)` avant `catch (IOException e)` provoquerait une erreur de compilation (bloc inatteignable).
- **Nuance : ne pas avaler les exceptions.** `catch (Exception e) { }` est une mauvaise pratique ; journaliser ou relancer (`throw`), éventuellement avec une exception personnalisée.
- 1 autre(s) point(s) de correction sont détaillés dans la fiche source.

## Syntaxe et exemples (blocs de code de la fiche)

### Bloc 1

```java
try (var in = new FileInputStream("f.bin")) {
    // use in
} catch (IOException e) {
    e.printStackTrace();
}
// in est fermé automatiquement
```

### Bloc 2

```java
catch (IOException | SQLException e) { ... }
```

### Bloc 3

```java
class SoldeInsuffisantException extends Exception {
    SoldeInsuffisantException(String message) { super(message); }
}
```

## Source et couverture

- **Source** : diapositives 232–246 du PPTX.
- **Non examiné** : 232, 234, 235, 238, 239, 240, 241, 243, 247 (diapositives essentiellement visuelles, contenu non transcrit).
- **Fiche détaillée** : `akari-java-v2-docs/cours/19-exceptions.md` ; matrice complète : `akari-java-v2-docs/couverture/MATRICE_COUVERTURE.md`.
- **Fidélité** : résumé du texte extrait ; aucune image n'est décrite ni inventée.
