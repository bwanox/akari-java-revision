# Chapitre 7 — Variables, types primitifs, enveloppeurs, casting, portée (diapositives 58–84)

**Diapositives 58–84** · résumé mobile · source détaillée : `akari-java-v2-docs/cours/07-variables-types.md`

> **Lecture** : le texte vient des diapositives dépouillées. Les mentions **Correction**, **Nuance** ou **Proposition** signalent un écart ou un ajout par rapport au support ; ils sont regroupés dans la section dédiée. Les images non examinées ne sont pas décrites.

## L'essentiel (synthèse de la source)

- **`byte`** : 8 bits · 0
- **`short`** : 16 bits · 0
- **`int`** : 32 bits · 0
- **`long`** : 64 bits · 0L
- **`float`** : 32 bits · 0.0f
- **`double`** : 64 bits · 0.0d
- **`char`** : 16 bits (UTF-16) · `'\u0000'`
- **`boolean`** : non spécifiée · `false`
- Les variables **locales** doivent être initialisées avant lecture ; les champs reçoivent une valeur par défaut.
- Le type `String` est une classe immuable ; `==` compare les références, `equals` le contenu.
- Une conversion implicite élargit (`int` → `long` → `double`) ; une conversion explicite rétrécit et peut perdre de l'information.

## Corrections, nuances et ajouts

- **Correction (diapo 60) : règles des identifiants.** Un identifiant Java peut commencer par une **lettre**, `_` ou `$` (mais les conventions déconseillent `_` et `$`). Le support omet ces deux cas. La limite « 247 caractères » n'existe pas dans la spécification Java ; la seule limite pratique est celle de la constante UTF-8 du fichier de classe (65535 octets). Depuis Java 9, `_` seul est un identifiant réservé et interdit. Suite dans la fiche détaillée.
- **Correction (diapos 63–64) : exemple `char` incohérent.** Le support écrit `char T = 'B'` puis `T = '\u0066'`. Or `'\u0066'` est le caractère `f`, pas `B`. Les deux notations ne sont pas équivalentes : (code : bloc 1)
- **Correction (diapo 64) : `boolean`.** Le support dit qu'« avec une variable boolean, c'est impossible d'effectuer une affectation ». C'est faux : on peut affecter `true` ou `false`. Ce qui est impossible, c'est la conversion entre `boolean` et un type numérique (`boolean b = 1;` ne compile pas, contrairement à C/C++).
- **Correction (diapo 68) : faute de nom.** `Long.parsLong` doit être `Long.parseLong`.
- **Correction (diapo 76) : boxing et unboxing sont inversés.** - **Boxing** (autoboxing) : conversion d'un primitif vers son enveloppe, `int → Integer`. - **Unboxing** : conversion d'une enveloppe vers le primitif, `Integer → int`. Le support écrit l'inverse. L'autoboxing existe depuis Java 5.
- **Correction (diapo 81) : `static` n'est pas un niveau d'accès.** `static` est un modificateur de variable/méthode, pas un droit d'accès. Les niveaux d'accès sont `private`, `protected`, `public` et le défaut (« package-private »). Une variable `protected` est accessible dans le même package **et** dans les sous-classes, même d'un autre package.
- **Précision (diapo 82) :** en Java, l'héritage de classe est toujours simple (`extends`), et il n'existe pas d'héritage `private`/`protected` comme en C++ ; on peut en revanche implémenter plusieurs interfaces.
- 2 autre(s) point(s) de correction sont détaillés dans la fiche source.

## Syntaxe et exemples (blocs de code de la fiche)

### Bloc 1

```java
char T = 'B';       // T vaut 'B'
T = '\u0066';       // T vaut 'f'
```

## Source et couverture

- **Source** : diapositives 58–84 du PPTX.
- **Non examiné** : 58, 65, 69, 70, 71, 72, 73, 74, 75, 78, 80, 83 (diapositives essentiellement visuelles, contenu non transcrit).
- **Fiche détaillée** : `akari-java-v2-docs/cours/07-variables-types.md` ; matrice complète : `akari-java-v2-docs/couverture/MATRICE_COUVERTURE.md`.
- **Fidélité** : résumé du texte extrait ; aucune image n'est décrite ni inventée.
