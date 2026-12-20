# TD1 · Révision mobile

**Source** : `Java - TD1.docx` (10 exercices, 1 image UML) · analyse détaillée : `akari-java-v2-docs/td/TD1.md`.

> **Lecture** : aucun corrigé officiel n'existe. Les solutions sont **proposées**. `OK` = fichier Java compilé et exécuté (JDK 26) ; `PARTIEL` = pistes ; `CONCEPTION` = pas de code. Les énoncés longs sont résumés, pas recopiés intégralement.

## Ex. 1 · `Voiture` — constructeur, getters, `toString`

- Champs : `id`, `marque`, `vitesse`, `puissance`.
- `id` auto-incrémenté : compteur `static`, champ `final`, pas de setter.
- Constructeur avec arguments ; getters/setters ; `toString`.
- Tester avec deux voitures pour voir deux `id` distincts.
- **Statut : OK** (`Ex1Voiture.java`).

## Ex. 2 · UML d'un site de vente

- Acteurs : consommateur, magasinier, administrateur.
- Cas : créer un compte, consulter le catalogue, commander, suivre, valider un compte, envoyer, gérer le stock.
- Classes : `Produit`, `Client`, `Commande`, `LigneCommande`, `Magasin`.
- Associations : client → commandes ; commande → lignes ; ligne → produit ; magasin → catalogue.
- Diagrammes demandés : cas d'utilisation, classes, séquence.
- **Statut : PARTIEL** (conception seulement, pas d'implémentation complète).

## Ex. 3 · Expressions régulières

- Jeu de caractères : `[a-zA-Z0-9]+`.
- `p` suivi de `q*` : `pq*`.
- Minuscules jointes par `_` : `[a-z]+(_[a-z]+)*`.
- Majuscule + minuscules : `[A-Z][a-z]+`.
- `p` … `q` : `p.*q` (`.` ne franchit pas le retour ligne par défaut).
- Contient `g` : `.*g.*` ; `g` au milieu : `^(?!g)(?=.*g).*(?<!g)$`.
- `\w+` pour lettres/chiffres/`_` ; e-mail : `[\w.+-]+@[\w-]+(\.[\w-]+)+`.
- Mot de passe : `^(?=.*[A-Za-z])(?=.*\d)(?=.*[^A-Za-z0-9]).{8,}$`.
- Entier : `[+-]?\d+` ; réel : `[+-]?\d+([.,]\d+)?`.
- Date : regex de format **puis** `LocalDate` strict (une regex ne vérifie pas le 31 février).
- **Statut : OK** (`Ex3Regex.java`).

## Ex. 4 · Log, dates, fichiers

- Menu Connexion/Déconnexion ; message de réussite.
- Écrire dans `log.txt` : date + heure + événement (`LocalDateTime`, `DateTimeFormatter`).
- Écriture en ajout : `new FileWriter(fichier, true)`, `PrintWriter`.
- Parties : comptes (`user.txt`), client Tesla, fichier de félicitations si anniversaire.
- Contrôles regex sur nom, ville, date `JJ/MM/AAAA` + validation de la date réelle.
- Gérer `IOException` ; fermer les flux (try-with-resources).
- **Statut : PARTIEL** (squelette + pistes ; parties Tesla/comptes non écrites).

## Ex. 5 · Interface `Crashable`

- Diagramme source (image du TD1) : `Crashable` est **réalisée par `Voiture` et `Avion`**.
- `Planeur` et `Jet` sont des **sous-classes** (dans le diagramme, d'`Avion`).
- `VehiculePrioritaire` hérite de `Voiture` ; `Ambulance` hérite de `VehiculePrioritaire`.
- `crash()` est déclarée dans l'interface et redéfinie dans les classes.
- **Statut : OK** (`Ex5Crashable.java`).

## Ex. 6 · Élus

- `Elu extends Personne` : liste d'assistants (`Personne`).
- Méthodes : `embaucher`, `licencier`, `verserDotation`.
- `EluMafieux` : n'embauche que les personnes du même nom.
- `EluEconome` : au plus 3000 DH par assistant ; le reste n'est pas dépensé.
- `EluEscroc` : au plus 3000 DH par assistant ; le reste va sur son compte suisse.
- Intérêt : manipulation polymorphe via `Elu e = new EluMafieux(...)`.
- **Statut : OK** (`Ex6Elus.java`).

## Ex. 7 · `Compte` bancaire

- Numéro unique auto-attribué (`static`), titulaire non modifiable, solde, découvert max, débit max.
- Invariants : solde ≥ −découvert max ; retrait ≤ débit max ; montants positifs.
- Méthodes : `crediter`, `debiter`, `virer`, `estADecouvert`, `debitAutorise`, `toString`.
- Phases : menu agent, contrôles regex, journaux transaction/événement, exceptions, fichier bilan.
- **Statut : PARTIEL/OK** (`Ex7Compte.java` compile et s'exécute sur le scénario du `main` ; les phases 2–4 ne sont pas garanties).

## Ex. 8 · Concessionnaire

- Classes : `Personne` → `Client`, `AgentMaintenance` ; `Voiture` ; `Maintenance`.
- Marques : classe abstraite `Marque` → Porsche, Ferrari, Mercedes, Maserati.
- Méthodes : `MCheck` (montant par mois), `QCheck` (quantité par mois), `Prime` (meilleur agent, 2000 DH).
- Ajouter regex et exceptions.
- **Statut : CONCEPTION** (pas de code).

## Ex. 9 · Agence de voyage

- Classes : `Client`, `Formule`, `Satisfaction`, `Personnel`.
- Client : nom, âge, genre, formule, destination, CIN, passeport (8 alphanumériques), dates d'expiration.
- Formule : référence, description, ville, dates aller/retour, prix TTC.
- Authentification : interface `Personne.checkLogin()` **puis** version avec exception.
- **Statut : CONCEPTION** (extraits de code seulement).

## Ex. 10 · Cabinet de recrutement

- Classes : `Competence` (soft/hard), `Offre`, `Referentiel`, `Analyse`, `FichierService`.
- Fichiers : `Hard.txt`, `Soft.txt`, `Offre.txt`, `analyse.txt`.
- Normaliser les compétences (`trim`, `equalsIgnoreCase`) et valider les dates.
- Analyse : nombre d'offres par compétence ; min, max, moyenne, médiane.
- Médiane : trier puis prendre le milieu (ou la moyenne des deux milieux si pair).
- **Statut : CONCEPTION** (pas de code complet).
