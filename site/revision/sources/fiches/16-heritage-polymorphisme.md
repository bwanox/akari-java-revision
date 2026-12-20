# Chapitre 16 — Héritage, redéfinition et polymorphisme (diapositives 193–220)

**Diapositives 193–220** · résumé mobile · source détaillée : `akari-java-v2-docs/cours/16-heritage-polymorphisme.md`

> **Lecture** : le texte vient des diapositives dépouillées. Les mentions **Correction**, **Nuance** ou **Proposition** signalent un écart ou un ajout par rapport au support ; ils sont regroupés dans la section dédiée. Les images non examinées ne sont pas décrites.

## L'essentiel (synthèse de la source)

- `extends` : héritage simple de classe ; `implements` : interfaces multiples.
- `super(...)` doit être la première instruction du constructeur ; `this(...)` aussi.
- Une méthode redéfinie garde le même nom et les mêmes paramètres ; le type de retour peut être covariantly plus précis (depuis Java 5).
- `@Override` est une sécurité de compilation.
- La redéfinition est résolue à l'exécution selon le **type réel** de l'objet ; la surcharge selon le **type déclaré** des arguments, à la compilation.
- `Object` est la racine : `equals`, `hashCode`, `toString`, `getClass`, `clone`, `wait/notify`...

## Corrections, nuances et ajouts

- **Correction (diapo 204/213) : les méthodes statiques ne sont ni surchargées ni redéfinies au sens du polymorphisme.** Une méthode statique peut être **surchargée** (même nom, paramètres différents) et **masquée** (*hidden*) par une sous-classe, mais il n'y a pas de dispatching dynamique : `Base.m()` est appelée selon le type de la référence. Suite dans la fiche détaillée.
- **Correction (diapo 216) : « ne jamais utiliser `==` pour les objets ».** C'est trop absolu. `==` teste l'**identité** (même objet) et est correct pour : `null`, les `enum`, et lorsque l'identité est explicitement voulue. `equals` teste le contenu, mais son implémentation par défaut dans `Object` est aussi l'identité. Règle pratique : `equals` pour comparer le contenu, `==` pour l'identité.
- **Précision (diapo 216) : contrat `equals`/`hashCode`.** Si `equals` est redéfinie, `hashCode` doit l'être aussi : deux objets égaux doivent avoir le même `hashCode`. Sinon, `HashMap`/`HashSet` se comportent mal. `equals` doit être réflexive, symétrique, transitive, cohérente et renvoyer `false` pour `null`.
- **Correction (diapo 202) : cas constructeurs.** Plus exactement, si la dérivée n'appelle pas `super(...)`, le compilateur insère `super()` : la base doit alors avoir un constructeur **accessible sans argument** (public, protected ou package selon la position). Le cas 3 du support est donc une conséquence, pas une règle différente.
- **Précision (diapo 207) : champs masqués.** Un champ n'est pas polymorphe : `super.n` ou `((Base)obj).n` accède au champ de la base. C'est une source de confusion ; éviter de dupliquer les noms de champs.
- **Précision (diapo 211) : tableaux et polymorphisme.** Un tableau de type `Base[]` peut contenir des `Derivee`. Attention : `Derivee[]` est un sous-type de `Base[]` (covariance), ce qui autorise des erreurs à l'exécution (`ArrayStoreException`) : (code : bloc 1)
- **Nuance (diapo 217) : composition vs héritage.** « Favoriser la composition sur l'héritage » est un principe classique : la composition est plus flexible et évite les hiérarchies rigides. Le support présente bien les deux, sans trancher.
- 2 autre(s) point(s) de correction sont détaillés dans la fiche source.

## Syntaxe et exemples (blocs de code de la fiche)

### Bloc 1

```java
Object[] t = new String[1];
t[0] = 42; // ArrayStoreException
```

### Bloc 2

```java
class Animal {
    void crier() { System.out.println("..."); }
}
class Chien extends Animal {
    @Override void crier() { System.out.println("Wouf"); }
}
Animal a = new Chien();
a.crier(); // Wouf : liaison dynamique
```

## Source et couverture

- **Source** : diapositives 193–220 du PPTX.
- **Non examiné** : 193, 195, 198, 199, 203, 205, 206, 211, 218, 220 (diapositives essentiellement visuelles, contenu non transcrit).
- **Fiche détaillée** : `akari-java-v2-docs/cours/16-heritage-polymorphisme.md` ; matrice complète : `akari-java-v2-docs/couverture/MATRICE_COUVERTURE.md`.
- **Fidélité** : résumé du texte extrait ; aucune image n'est décrite ni inventée.
