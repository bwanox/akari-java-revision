# Chapitre 19 — Exceptions (diapositives 232–246)

> **Source** : diapositives 232 à 246 (la 247 est une page de transition « Travaux dirigés »).
> **Statut** : texte extrait ; hiérarchies et exemples des diapositives 234–235, 238–241 et 243 **non examinés**.

## 19.1 Ce que dit la source

- **Diapo 233** : une **exception** est une dérogation à une règle générale, un événement informatique qui, s'il n'est pas géré, provoque une anomalie et/ou l'arrêt de l'exécution. Exemples : manipulation de pointeurs, division par zéro, échec de lecture/écriture, dépassement de tableau.
- **Diapo 234** : gestion des exceptions : prévoir les méthodes qui peuvent en générer, puis se brancher sur un traitement prévu.
- **Diapo 235** : en Java, une exception est une **classe** ; gestion par :
  - `throws` : identifier les méthodes susceptibles de générer une exception ;
  - `try` : entourer le bloc de traitement ;
  - `catch` : traiter l'exception si elle survient.
- **Diapo 236** : exemple : `throws` en en-tête de méthode, `throw new Exception(...)` pour générer, classe dérivée d'`Exception`.
- **Diapo 237** : exemple.
- **Diapo 238** : gestion (diagramme).
- **Diapo 239** : gestion de plusieurs exceptions (diagrammes).
- **Diapo 240–241** : transmission d'information au gestionnaire.
- **Diapo 242** : exceptions standard : `Throwable` est la racine ; `Error` (ressources système) et `Exception` ; les exceptions surviennent à l'exécution et à la compilation.
- **Diapo 243** : exemple.
- **Diapo 244** : `try` imbriqué : une instruction peut générer une exception à gérer séparément.
- **Diapo 245** : `finally` : bloc exécuté dans tous les cas, après `try-catch`.
- **Diapo 246** : propagation : si l'exception n'est pas interceptée localement, elle remonte la pile d'appels jusqu'à interception ou jusqu'en bas.
- **Diapo 247** : transition TD.

## 19.2 Points clés à retenir

- Hiérarchie : `Throwable` → `Error` / `Exception` ; `Exception` → `RuntimeException` (non vérifiée) et exceptions vérifiées.
- **Vérifiées** (*checked*) : doivent être capturées ou déclarées (`throws`), ex. `IOException`, `SQLException`.
- **Non vérifiées** (*unchecked*) : `RuntimeException` et ses sous-classes, ex. `NullPointerException`, `ArrayIndexOutOfBoundsException`, `ArithmeticException`, `IllegalArgumentException` ; `Error` (ex. `OutOfMemoryError`) est en général irrécupérable.
- `try` / `catch` / `finally`, `throw`, `throws`.
- `try-with-resources` (Java 7+) ferme automatiquement les ressources `AutoCloseable`.
- Un `catch` doit aller du plus spécifique au plus général.

## 19.3 Corrections et nuances

**Correction (diapo 233) : « erreur de manipulation des pointeurs ».**
Java n'a pas de pointeurs explicites. L'équivalent est `NullPointerException` (référence `null`). Le support garde un vocabulaire C/C++.

**Précision (diapo 242) : vérifiée vs non vérifiée.**
Le support dit que les exceptions se produisent « pendant l'exécution et la compilation ». Plus exactement :
- une exception **vérifiée** est contrôlée **à la compilation** (le compilateur exige un `catch` ou un `throws`) mais se produit à l'exécution ;
- une exception **non vérifiée** n'est pas contrôlée par le compilateur ;
- les `Error` sont des problèmes graves, souvent non récupérables.

**Précision (diapo 245) : `finally`.**
`finally` s'exécute même après un `return` dans `try` ou `catch` (et peut écraser la valeur de retour !), sauf `System.exit()` ou arrêt brutal de la JVM. `try-with-resources` est souvent préférable pour les ressources.

**Complément (hors source) : `try-with-resources`.**
```java
try (var in = new FileInputStream("f.bin")) {
    // use in
} catch (IOException e) {
    e.printStackTrace();
}
// in est fermé automatiquement
```

**Complément (hors source) : multi-catch (Java 7).**
```java
catch (IOException | SQLException e) { ... }
```

**Précision (diapo 239) : ordre des `catch`.**
`catch (Exception e)` avant `catch (IOException e)` provoquerait une erreur de compilation (bloc inatteignable).

**Nuance : ne pas avaler les exceptions.**
`catch (Exception e) { }` est une mauvaise pratique ; journaliser ou relancer (`throw`), éventuellement avec une exception personnalisée.

**Proposition (hors source) : exception personnalisée.**
```java
class SoldeInsuffisantException extends Exception {
    SoldeInsuffisantException(String message) { super(message); }
}
```

## 19.4 Diapositives visuelles non examinées

- **Diapo 232** : page de section.
- **Diapos 234–235** : diagrammes de gestion.
- **Diapos 238–241** : diagrammes et exemples.
- **Diapo 243** : exemple.
- **Diapo 247** : page « Travaux dirigés » (logo).

## 19.5 Références

- Source : diapositives 232–246.
- Chapitres liés : 13 (fichiers), 16 (héritage : une exception est une classe).
- Exercices liés : TD1 Ex.7 (phase 3 : exceptions sur montants et fichiers), TD2 Ex.3 (exceptions sur les notes), TD2 Ex.5 (exceptions de saisie).
