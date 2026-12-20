# TD2 · Révision mobile

**Source** : `Java - TD2.docx` (7 exercices, aucune image) · analyse détaillée : `akari-java-v2-docs/td/TD2.md`.

> **Lecture** : aucun corrigé officiel n'existe. Les solutions sont **proposées**. `OK` = fichier Java compilé et exécuté (JDK 26) ; `CONCEPTION` = pas de code exécutable. Les exercices 5 à 7 dépendent de Swing, JDBC et de bibliothèques externes absentes du cours fourni.

## Ex. 1 · `Voiture` et sa pile interne

- `Voiture` contient une classe interne `Pile`.
- `roule(int n)` consomme des unités ; un compteur suit les unités consommées.
- Pile vide ⇒ la voiture s'arrête.
- Seule `Voiture` est visible en UML : la pile est interne.
- **Statut : OK** (`Ex1VoiturePile.java`).

## Ex. 2 · `Cours<T>` générique

- Classe générique `Cours<T>` ; classe interne `Etudiant` avec `id` de type `T` et `nom`.
- Collection `ArrayList<Etudiant>`.
- Méthodes : `ajouterEtudiant(T id, String nom)`, `afficherEtudiants()`, `supprimerEtudiant(T id)`.
- Comparer avec `equals`, pas `==` ; `T` ne peut pas être un primitif.
- **Statut : OK** (`Ex2Cours.java`).

## Ex. 3 · `Eleve` et moyenne en O(1)

- Attributs : `nom`, `ArrayList<Integer> listeNotes`, `moyenne`.
- Un constructeur qui n'initialise que le nom.
- `ajouterNote(int)` : borne 0..20, met à jour la moyenne **sans reparcourir** la liste.
- Astuce : maintenir `somme` et `nombre` ; `moyenne = somme / nombre` (0 si aucune note).
- `toString` du type `Sophie (12.25)`.
- Question 4 : `Eleve extends Personne` ; question 5 : exceptions.
- **Statut : OK** (`Ex3Eleve.java`).

## Ex. 4 · `Bibliotheque`

- `HashMap<String, ArrayList<Livre>>` : catégorie → livres.
- Classe interne `Livre` : `titre`, `auteur`, `annee`.
- `ajouterLivre` crée la catégorie si absente (`computeIfAbsent`).
- `afficherLivres`, `supprimerLivre` (`removeIf`), `trierLivresParAnnee` (`Comparator.comparingInt`).
- **Statut : OK** (`Ex4Bibliotheque.java`).

## Ex. 5 · Étudiants : GUI, JDBC, scraping

- Modèle : `Personne` → `Etudiant` (CNE, année, filière) ; `Admin` ; `DAO`.
- Login : au moins 4 caractères sans chiffre (`^[A-Za-z]{4,}$`).
- Mot de passe : 8 symboles min., première majuscule, reste alphanumérique, finit par `#` (`^[A-Z][A-Za-z0-9]{6,}#$`).
- Date `JJ/MM/AAAA` + validation réelle ; nom/prénom alphabétiques ; CNE entier ; année 1..5.
- GUI Swing : saisie, connexion, menu, `JTable` ; base : `PreparedStatement`, `try-with-resources`.
- **Statut : CONCEPTION** (non exécuté ; Swing/JDBC absents du cours).

## Ex. 6 · Scraping de google.com

- Récupérer le titre et les `href` des balises `<a>`.
- Outils : `HttpClient` (Java 11) ou Jsoup ; parser le HTML.
- GUI : champ URL + bouton ; table `Scrapping` en base ; réaffichage en tableau.
- Contraintes : HTML dynamique, blocage possible, respect de `robots.txt` et des conditions d'utilisation.
- **Statut : CONCEPTION** (non exécuté ; dépend du réseau et d'une bibliothèque externe).

## Ex. 7 · Données climat

- `Climat` : ressenti, vent, humidité, UV, nuages, pluie, état, date/heure.
- ETL : `Extract` (weather.com), `Transform` (formatage, setters), `Loading` (base, table `Climat`).
- GUI : ville, date, lancer, compte rendu, chargement, `JTable`.
- `Visu` : courbe chronologique avec JFreeChart.
- **Statut : CONCEPTION** (non exécuté ; dépend de weather.com, JDBC et JFreeChart).
