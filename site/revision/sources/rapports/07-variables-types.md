# Chapitre 7 — Variables, types primitifs, enveloppeurs, casting, portée (diapositives 58–84)

> **Source** : diapositives 58 à 84.
> **Statut** : texte extrait ; exemples et tableaux visuels des diapositives 78, 80 et 83 **non examinés**.

## 7.1 Ce que dit la source

- **Diapo 59** : une **variable** est un emplacement mémoire réservé lors de la déclaration. Catégories :
  - variable d'**instance** (ou d'objet) : un exemplaire par objet ;
  - variable de **classe** (`static`) : unique, partagée entre les objets ;
  - variable **locale** : déclarée dans une méthode ;
  - **paramètre** : variable reçue à l'appel d'une méthode.
- **Diapo 60** : syntaxe `<TYPE> <NOMVARIABLE>;`. Règles annoncées : commencer par une lettre ; lettres, chiffres et `_` ; sensibilité à la casse ; « taille non limitée » (le support affirme que le compilateur ne prend en compte que les 247 premiers caractères) ; pas de mot réservé. Exemple : `int a, b, c;`.
- **Diapos 61–65** : **8 types primitifs** : `char`, `byte`, `short`, `int`, `long`, `float`, `double`, `boolean`.
  - entiers en décimal, hexadécimal ou octal ;
  - réels en décimal ou notation exponentielle (`1.234E+8`, `5E-2`) ;
  - `char` stocke une valeur Unicode ;
  - `String` n'est **pas** un type primitif, c'est une classe ;
  - `boolean` : deux états (vrai/faux) ;
  - littéraux numériques : binaire `0b`, hexadécimal `0x`, suffixes `F/f` (float) et `L/l` (long).
- **Diapos 66–77** : **enveloppeurs** (*wrappers*) `Byte`, `Short`, `Integer`, `Long`, `Float`, `Double`, `Character`, `Boolean`… : objets représentant les primitifs, avec des méthodes utilitaires (`Integer.parseInt`, `MAX_VALUE`, `MIN_VALUE`, `intValue`, etc.), la classe `Number`, la classe `Void`, le **boxing/unboxing**.
- **Diapo 78** : conversion de type (**casting** ou transtypage) : implicite (sans perte, faite par le compilateur) ou explicite (forcée, avec risque de perte).
- **Diapos 79–80** : **portée** : locale (bloc/méthode), de classe, paramètres.
- **Diapos 81–83** : niveaux d'accès : `private`, `protected`, `public`, `static` et « default » (paquetage).
- **Diapo 84** : **durée de vie** : locale (pendant le traitement), d'objet (tant que l'instance est disponible), `static` (toute la durée du programme).

## 7.2 Points clés à retenir

| Type | Taille indicative | Valeur par défaut (champ) |
|---|---|---|
| `byte` | 8 bits | 0 |
| `short` | 16 bits | 0 |
| `int` | 32 bits | 0 |
| `long` | 64 bits | 0L |
| `float` | 32 bits | 0.0f |
| `double` | 64 bits | 0.0d |
| `char` | 16 bits (UTF-16) | `'\u0000'` |
| `boolean` | non spécifiée | `false` |

- Les variables **locales** doivent être initialisées avant lecture ; les champs reçoivent une valeur par défaut.
- Le type `String` est une classe immuable ; `==` compare les références, `equals` le contenu.
- Une conversion implicite élargit (`int` → `long` → `double`) ; une conversion explicite rétrécit et peut perdre de l'information.

## 7.3 Corrections et nuances

**Correction (diapo 60) : règles des identifiants.**
Un identifiant Java peut commencer par une **lettre**, `_` ou `$` (mais les conventions déconseillent `_` et `$`). Le support omet ces deux cas. La limite « 247 caractères » n'existe pas dans la spécification Java ; la seule limite pratique est celle de la constante UTF-8 du fichier de classe (65535 octets). Depuis Java 9, `_` seul est un identifiant réservé et interdit. Les mots-clés sont bien interdits.

**Correction (diapos 63–64) : exemple `char` incohérent.**
Le support écrit `char T = 'B'` puis `T = '\u0066'`. Or `'\u0066'` est le caractère `f`, pas `B`. Les deux notations ne sont pas équivalentes :
```java
char T = 'B';       // T vaut 'B'
T = '\u0066';       // T vaut 'f'
```

**Correction (diapo 64) : `boolean`.**
Le support dit qu'« avec une variable boolean, c'est impossible d'effectuer une affectation ». C'est faux : on peut affecter `true` ou `false`. Ce qui est impossible, c'est la conversion entre `boolean` et un type numérique (`boolean b = 1;` ne compile pas, contrairement à C/C++).

**Correction (diapo 68) : faute de nom.** `Long.parsLong` doit être `Long.parseLong`.

**Correction (diapo 76) : boxing et unboxing sont inversés.**
- **Boxing** (autoboxing) : conversion d'un primitif vers son enveloppe, `int → Integer`.
- **Unboxing** : conversion d'une enveloppe vers le primitif, `Integer → int`.

Le support écrit l'inverse. L'autoboxing existe depuis Java 5.

**Correction (diapo 81) : `static` n'est pas un niveau d'accès.**
`static` est un modificateur de variable/méthode, pas un droit d'accès. Les niveaux d'accès sont `private`, `protected`, `public` et le défaut (« package-private »). Une variable `protected` est accessible dans le même package **et** dans les sous-classes, même d'un autre package.

**Précision (diapo 82) :** en Java, l'héritage de classe est toujours simple (`extends`), et il n'existe pas d'héritage `private`/`protected` comme en C++ ; on peut en revanche implémenter plusieurs interfaces.

**Précision (diapo 84) :** une variable d'instance peut survivre tant que l'objet est **atteignable** ; le ramasse-miettes peut libérer un objet encore référencé par une variable locale si celle-ci n'est plus utilisée (optimisation), ce qui nuance la notion de « durée de vie » simplifiée du support.

**Nuance (diapo 62) :** le « signe par défaut » signifie qu'un littéral entier est positif par défaut ; le signe `-` est un opérateur unaire.

## 7.4 Diapositives visuelles non examinées

- **Diapo 58** : page de section.
- **Diapo 65** : exemples de littéraux (image).
- **Diapos 69–75** : tableaux des méthodes de `Number` et `Character` (images).
- **Diapo 78** : schéma du casting implicite/explicite **non examiné**.
- **Diapos 80, 83** : exemples de portée et de niveaux d'accès (images).

## 7.5 Références

- Source : diapositives 58–84.
- Chapitres liés : 8 (constantes/enums), 9 (opérateurs), 15 (classes/objets), 20 (génériques : types paramétrés = types de référence).
- Exercices liés : TD1 Ex.1 (attributs et constructeur), TD2 Ex.2 (`Cours<T>`), TD2 Ex.3 (`Eleve`).
