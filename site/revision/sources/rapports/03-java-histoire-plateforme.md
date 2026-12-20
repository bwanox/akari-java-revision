# Chapitre 3 — Java : histoire et plateforme (diapositives 15–21)

> **Source** : diapositives 15 à 21.
> **Statut** : texte extrait ; figures des diapositives 15, 18, 20 et 21 **non examinées**.

## 3.1 Ce que dit la source

- **Diapo 16** : Java est un langage de haut niveau, basé sur les classes, orienté objet et multiplateforme. Les applications sont compilées en **bytecode**, exécutable sur toute **JVM**, quelle que soit l'architecture. La syntaxe est proche de C et C++. Le support cite 2019 et 9 millions de développeurs (chiffre de l'époque).
- **Diapo 17 (historique)** : l'équipe « Green Project » de Sun Microsystems, avec **J. Gosling**, voulait un programme embarqué dans le boîtier Star7 (télécommande universelle), peu gourmand en mémoire, processeur et énergie ; C++ n'étant pas adapté, un nouveau langage, **Oak**, est créé en **1991**, exposé en 1992 avec le PDA Star7, puis renommé **Java**. Le support dit que la première version de Java a été présentée en **1994**.
- **Diapo 18** : le langage a été créé par J. Gosling et P. Naughton à l'issue du projet Green de Sun, en 1991.
- **Diapo 19 (versions)** : liste 1995 Java 1.0 Oak ; 2000 Java 1.2 « Java 2 » (JSE et JEE) ; 2004 Java 5 « Tiger » ; 2006 ouverture du code de javac et HotSpot sous GPL et Java 6 « Mustang » ; 2009-2010 rachat de Sun par Oracle ; 2012 Java 7 « Dolphin » ; 2014 Java 8 ; 2017 Java 9 ; 2018 Java 10 ; 2019 Java 11 « prévue ».
- **Diapo 20** : graphique « Nombre de classes en Java (JSE) depuis sa sortie » (image).
- **Diapo 21** : trois environnements : JSE, JEE et JME.

## 3.2 Points clés à retenir

- Trois idées fondatrices : **portabilité** (bytecode + JVM), **POO**, syntaxe proche de C/C++.
- Oak (1991) → Java (1995) : le langage est né pour l'embarqué avant de viser le Web et l'entreprise.
- Sun Microsystems a été racheté par Oracle en 2010.
- Les trois éditions historiques : Java SE (standard), Java EE (entreprise), Java ME (embarqué/mobile).

## 3.3 Corrections et nuances

**Correction (diapo 19) : chronologie des versions.**
La liste du support est approximative. Quelques repères exacts :
- Java 1.0 : 1996 (annonce publique en 1995) ;
- Java 2 (1.2) : 1998 ; la séparation SE/EE/ME et le nom « Java 2 » datent de 1999 ;
- Java 5 : 2004 ; Java 6 : 2006 ; Java 7 : **2011** (et non 2012) ; Java 8 : 2014 ;
- Java 9 : 2017 ; Java 10 : mars 2018 ; **Java 11 : septembre 2018** (LTS), et non « prévue en 2019 » ;
- Java 17 : 2021 (LTS) ; Java 21 : 2023 (LTS) ; Java 25 : 2025 (LTS).

Java suit depuis 2017 un rythme de sortie de six mois ; les versions dites **LTS** (8, 11, 17, 21, 25) sont les plus utilisées en production.

**Nuance (diapo 17) :** le nom **Oak** a été abandonné pour **Java** en 1995, et non à la date de 1994. La confusion entre 1994 (premiers prototypes) et 1995 (annonce publique, SunWorld) est fréquente ; le support reste imprécis.

**Correction (diapo 21) : nomenclature actuelle.**
- **Java SE** reste la plateforme standard.
- **Java EE** a été transférée à la Fondation Eclipse en 2017 et s'appelle désormais **Jakarta EE** (paquetages `jakarta.*` au lieu de `javax.*`).
- **Java ME** est aujourd'hui une plateforme de niche, en grande partie historique.

**Nuance (diapo 16) :** « multiplateforme » signifie que le **bytecode** est portable, pas que l'application est identique partout : la JVM dépend de l'OS et l'interface graphique peut varier. Le chiffre de 9 millions de développeurs est une donnée de 2019 citée par le support, non vérifiée ici.

## 3.4 Diapositives visuelles non examinées

- **Diapo 15** : page de section « Langage de programmation orienté objet », logos **non transcrits**.
- **Diapo 18** : frise chronologique `image24.png` **non transcrite**.
- **Diapo 20** : graphique `image27.png`/`image28.png` **non transcrit**.
- **Diapo 21** : logos et schéma JSE/JEE/JME **non transcrits**.

## 3.5 Références

- Source : diapositives 15–21.
- À rapprocher du chapitre 4 (JVM/JRE/JDK) et du chapitre 5 (IDE et premier programme).
