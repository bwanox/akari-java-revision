# TD2 — Analyse des 7 exercices

> **Source** : `Java - TD2.docx` (7 exercices, aucune image).
> **Convention** : « TD2 Ex. N, §k » renvoie à l'exercice et au paragraphe de l'extraction (`Java__TD2_dump.txt`).
> **Aucun corrigé officiel n'existe dans les sources** : toutes les solutions sont marquées **Solution proposée**.
> **État** : `complet` (solution existante), `partiel` (pistes + code incomplet), `non traité` (conception seulement).

## Synthèse

| Ex. | Thème | État | Référence du code |
|---|---|---|---|
| 1 | Classe externe/interne (`Voiture` + pile) | complet (solution existante) | `akari-java-course-deliverables/solutions-tests/td2/Ex1VoiturePile.java` |
| 2 | Générique `Cours<T>` + classe interne + collection | complet (solution existante) | `.../td2/Ex2Cours.java` |
| 3 | Collection `Eleve` + moyenne en temps constant | complet (solution existante) | `.../td2/Ex3Eleve.java` |
| 4 | `Bibliotheque` : `HashMap` + classe interne + tri | complet (solution existante) | `.../td2/Ex4Bibliotheque.java` |
| 5 | GUI / JDBC / scraping (fiches étudiant) | non traité (conception) | aucun code |
| 6 | Scraping google.com + GUI + BDD | non traité (conception) | aucun code |
| 7 | Données climat : scraping, BDD, JFreeChart | non traité (conception) | aucun code |

Les fichiers de `solutions-tests/` sont des solutions proposées. Les neuf fichiers TD1/TD2 ont été **compilés et exécutés avec succès** sous JDK 26 dans cette passe (`akari-java-v2-docs/build/rapport_verification.txt`). Les exercices 5 à 7 exigent Swing, JDBC, un pilote de base de données, Jsoup et JFreeChart : ces technologies ne sont pas couvertes par le cours fourni (le plan les annonce mais le PPTX s'arrête à la Partie I).

---

## Exercice 1 — Classe externe / interne : voiture et pile

### Énoncé (source, §0–5)
Une voiture dispose d'une pile. Si la pile est vide, la voiture s'arrête. `roule(int n)` consomme des unités de pile ; le tableau de bord affiche un compteur des unités consommées. Seule la classe `Voiture` est visible en UML.

### Solution proposée
```java
public class Ex1VoiturePile {

    static class Voiture {
        private final Pile pile;
        private int compteurConsomme;

        Voiture(int capacite) { this.pile = new Pile(capacite); }

        class Pile {   // classe interne : participe à l'état de la Voiture
            private final int[] elements;
            private int sommet;
            Pile(int capacite) { elements = new int[capacite]; }
            boolean estVide() { return sommet == 0; }
            boolean estPleine() { return sommet == elements.length; }
            void empiler(int v) {
                if (estPleine()) throw new IllegalStateException("Pile pleine");
                elements[sommet++] = v;
            }
            int depiler() {
                if (estVide()) throw new IllegalStateException("Pile vide");
                return elements[--sommet];
            }
        }

        void charger(int unites) { for (int i = 0; i < unites; i++) pile.empiler(1); }

        boolean roule(int n) {
            while (n > 0 && !pile.estVide()) {
                pile.depiler();
                compteurConsomme++;
                n--;
            }
            return !pile.estVide(); // la voiture s'arrête si la pile est vide
        }

        int getCompteur() { return compteurConsomme; }
    }

    public static void main(String[] args) {
        Voiture v = new Voiture(10);
        v.charger(5);
        System.out.println(v.roule(3) + " compteur=" + v.getCompteur()); // true 3
        System.out.println(v.roule(5) + " compteur=" + v.getCompteur()); // false 5
    }
}
```
**UML proposé** : `Voiture` contient une `Pile` (composition, losange noir), `Pile` est une classe interne ; `Voiture` a `+ roule(int): boolean`, `+ charger(int)`, `+ getCompteur(): int`.

### État et vérification
- Solution existante : `Ex1VoiturePile.java`, **compilée et exécutée avec succès** (JDK 26 ; voir `build/rapport_verification.txt`).
- Le choix « classe interne non statique » est proposé ; une classe interne statique fonctionnerait aussi, mais l'énoncé impose « la seule classe UML visible est Voiture ».

---

## Exercice 2 — `Cours<T>` : classe générique, classe interne, collection

### Énoncé (source, §6–28)
Créer `Cours<T>` avec une classe interne `Étudiant` (`id` de type `T`, `nom` `String`), des méthodes `ajouterÉtudiant(T id, String nom)`, `afficherÉtudiants()`, `supprimerÉtudiant(T id)`, puis un `Main` avec des identifiants `Integer`.

### Solution proposée
```java
import java.util.ArrayList;
import java.util.List;

public class Ex2Cours<T> {

    class Etudiant {
        private final T id;
        private final String nom;
        Etudiant(T id, String nom) { this.id = id; this.nom = nom; }
        @Override public String toString() { return id + " - " + nom; }
    }

    private final List<Etudiant> etudiants = new ArrayList<>();

    public void ajouterEtudiant(T id, String nom) { etudiants.add(new Etudiant(id, nom)); }

    public void afficherEtudiants() {
        if (etudiants.isEmpty()) { System.out.println("Aucun étudiant"); return; }
        for (Etudiant e : etudiants) System.out.println(e);
    }

    public void supprimerEtudiant(T id) {
        etudiants.removeIf(e -> e.id.equals(id));
    }

    public static void main(String[] args) {
        Cours<Integer> c = new Cours<>();
        c.ajouterEtudiant(1, "Alice");
        c.ajouterEtudiant(2, "Bob");
        c.afficherEtudiants();
        c.supprimerEtudiant(1);
        c.afficherEtudiants();
    }
}
```
**Points clés** : `T` ne peut pas être un primitif ; `id.equals(...)` et non `==` ; la classe interne `Etudiant` peut accéder au paramètre de type `T` de la classe externe.

### État et vérification
- Solution existante : `Ex2Cours.java`, **compilée et exécutée avec succès** (JDK 26 ; voir `build/rapport_verification.txt`).

---

## Exercice 3 — `Eleve` : collection et moyenne en temps constant

### Énoncé (source, §33–63)
`Eleve` a `nom` (`String`), `listeNotes` (`ArrayList<Integer>`) et `moyenne` (`double`, toujours égale à la moyenne des notes ; 0 si aucune note). Un seul constructeur initialise le nom. Cinq méthodes : `getMoyenne()`, `getNom()`, `getListeNotes()`, `ajouterNote(int)` (note < 0 → 0 ; note > 20 → 20 ; mise à jour de la moyenne **en temps constant**), `toString()` (ex. `"Sophie (12.25)"`). Puis : diagrammes, implémentation, test, `Eleve` hérite de `Personne`, exceptions.

### Solution proposée
```java
import java.util.ArrayList;

class Personne {
    protected String nom;
    Personne(String nom) { this.nom = nom; }
}

class Eleve extends Personne {
    private final ArrayList<Integer> listeNotes = new ArrayList<>();
    private double moyenne;
    private long somme;          // optimisation : somme et nombre
    private int nombre;

    Eleve(String nom) { super(nom); }

    public double getMoyenne() { return moyenne; }
    public String getNom() { return nom; }
    public ArrayList<Integer> getListeNotes() { return new ArrayList<>(listeNotes); }

    public void ajouterNote(int note) {
        if (note < 0) note = 0;
        if (note > 20) note = 20;
        listeNotes.add(note);
        somme += note;
        nombre++;
        moyenne = (double) somme / nombre; // O(1), pas de re-parcours
    }

    @Override public String toString() {
        return nom + " (" + moyenne + ")";
    }
}
```
**Justification du O(1)** : le support insiste sur « temps constant, et non proportionnel au nombre de notes ». On maintient `somme` et `nombre` au lieu de recalculer la moyenne à chaque ajout. La moyenne peut aussi être mise à jour par `moyenne = (moyenne * (nombre - 1) + note) / nombre`, mais la somme entière évite les erreurs d'arrondi cumulées.

**Exceptions proposées** (question 5) : `NoteInvalideException` si l'on choisit de refuser au lieu de borner, `ListeVideException` pour `getMoyenne` si la politique l'exige (le sujet impose 0, donc pas d'exception ici).

### État et vérification
- Solution existante : `Ex3Eleve.java`, **compilée et exécutée avec succès** (JDK 26 ; voir `build/rapport_verification.txt`).
- La version du sujet borne les notes (0..20) ; elle ne doit donc pas lever d'exception pour une note hors bornes, sauf choix documenté.

---

## Exercice 4 — `Bibliotheque` : `HashMap`, classe interne, tri

### Énoncé (source, §64–88)
`Bibliotheque` stocke `HashMap<String, ArrayList<Livre>>` (catégorie → livres). `Livre` interne avec `titre`, `auteur`, `annee`. Méthodes : `ajouterLivre(categorie, titre, auteur, annee)` (créer la catégorie si absente), `afficherLivres()`, `supprimerLivre(categorie, titre)`, `trierLivresParAnnee(categorie)`. `Main` de test.

### Solution proposée
```java
import java.util.*;

public class Ex4Bibliotheque {

    class Livre {
        private final String titre, auteur;
        private final int annee;
        Livre(String titre, String auteur, int annee) {
            this.titre = titre; this.auteur = auteur; this.annee = annee;
        }
        @Override public String toString() {
            return titre + " (" + auteur + ", " + annee + ")";
        }
    }

    private final Map<String, ArrayList<Livre>> livres = new HashMap<>();

    public void ajouterLivre(String categorie, String titre, String auteur, int annee) {
        livres.computeIfAbsent(categorie, k -> new ArrayList<>())
              .add(new Livre(titre, auteur, annee));
    }

    public void afficherLivres() {
        livres.forEach((cat, liste) -> {
            System.out.println("== " + cat);
            liste.forEach(System.out::println);
        });
    }

    public void supprimerLivre(String categorie, String titre) {
        ArrayList<Livre> liste = livres.get(categorie);
        if (liste != null) liste.removeIf(l -> l.titre.equals(titre));
    }

    public void trierLivresParAnnee(String categorie) {
        ArrayList<Livre> liste = livres.get(categorie);
        if (liste != null) liste.sort(Comparator.comparingInt(l -> l.annee));
    }

    public static void main(String[] args) {
        Ex4Bibliotheque b = new Ex4Bibliotheque();
        b.ajouterLivre("Science", "Java", "Auteur A", 2018);
        b.ajouterLivre("Science", "Algo", "Auteur B", 2010);
        b.afficherLivres();
        b.trierLivresParAnnee("Science");
        b.afficherLivres();
    }
}
```
**Points clés** : `computeIfAbsent` évite le test `if (liste == null)` ; `removeIf` évite les erreurs de suppression pendant un parcours ; `Comparator.comparingInt` trie sans écrire de `compare` manuel.

### État et vérification
- Solution existante : `Ex4Bibliotheque.java`, **compilée et exécutée avec succès** (JDK 26 ; voir `build/rapport_verification.txt`).

---

## Exercice 5 — GUI / JDBC / scraping : fiches étudiant

### Énoncé (source, §89–135)
Étudiant = personne + CNE, année d'étude, filière ; personne = nom, prénom, date de naissance. L'administration saisit/consulte et génère un fichier de la liste.
Conception (diagrammes), puis :
1. classes et méthodes, constructeurs, getters/setters, `toString`, `affiche`, collection, test ;
2. authentification (créer compte/se connecter), login ≥ 4 caractères sans chiffre, mot de passe ≥ 8 symboles avec première majuscule, reste alphanumérique, dernier caractère `#` ; regex + exceptions ; contrôle date `JJ/MM/AAAA`, nom/prénom alphabétiques, CNE entier, année 1..5 ; consultation du fichier ; tests OK/KO ;
3. interface graphique de saisie/connexion/menu ;
4. base de données table `Etudiant` (connexion, insertion, consultation, génération de fichier) ;
5. scraping d'une page d'étudiants, insertion en base, graphiques par année/filière.

### Pistes de conception (non traité)
```text
Personne { nom: String, prenom: String, dateNaissance: LocalDate }
Etudiant extends Personne { cne: int, annee: int, filiere: String }
Admin { login: String, motDePasse: String }
GestionEtudiants { List<Etudiant>; ajouter(); consulter(); genererFichier() }
EtudiantDAO { Connection; insert(Etudiant); findAll() }
```
**Regex utiles** :
- login : `^[A-Za-z]{4,}$` (4 caractères minimum, sans chiffre) ;
- mot de passe : `^[A-Z][A-Za-z0-9]{6,}#$` (au moins 8 symboles : 1 majuscule + 6 alphanumériques + `#`) ;
- date : `^(0[1-9]|[12]\\d|3[01])/(0[1-9]|1[0-2])/\\d{4}$` + `LocalDate` strict ;
- nom/prénom : `^\\p{L}[\\p{L} -]*$` ;
- CNE : `^\\d+$` ; année : `^[1-5]$`.

**Architecture GUI proposée** : Swing (`JFrame`, `JPanel`, `JTextField`, `JPasswordField`, `JButton`, `JTable`, `DefaultTableModel`), contrôleurs séparés des vues.
**JDBC proposé** : `DriverManager.getConnection(url, user, password)`, `PreparedStatement` (jamais de concaténation SQL), `try-with-resources`, `SQLException` gérée.

### État et vérification
- **Non traité** : architecture et regex seulement. Aucune interface Swing ni connexion JDBC n'a été écrite ou exécutée.
- Le cours fourni ne couvre ni Swing ni JDBC (voir `cours/06-plan-evaluation.md`).

---

## Exercice 6 — Scraping de google.com, GUI et base de données

### Énoncé (source, §132–143)
Partie 1 : scraper google.com (titre, attributs `href` de chaque balise `<a>`) et afficher le résultat en console.
Partie 2 : interface graphique (saisie de l'URL, bouton « Scrapping », affichage).
Partie 3 : connexion à une base de données, insertion dans une table `Scrapping`, récupération et affichage en tableau.

### Pistes de conception (non traité)
```text
Scraper { String url; Document fetch(); List<Lien> extraire(); }
Lien { String titre; String href; }
ScrapperDAO { insert(Lien); List<Lien> findAll(); }
IHM { JTextField url; JButton scrapping; JTextArea / JTable }
```
**Technique** : `java.net.http.HttpClient` (Java 11) ou Jsoup pour parser le HTML ; `Document.select("a[href]")`.
**Limites à connaître** :
- google.com renvoie un HTML dynamique et peut bloquer les requêtes automatisées ; le résultat diffère d'un navigateur ;
- il faut respecter `robots.txt`, les conditions d'utilisation et ne pas surcharger le site ;
- l'exécution dépend du réseau et d'une bibliothèque externe (Jsoup), non disponibles dans le cours fourni.

### État et vérification
- **Non traité** : aucune exécution réseau dans cette passe. Impossible de garantir un résultat reproductible sans bibliothèque ni accès réseau.

---

## Exercice 7 — Données climat : scraping, stockage, visualisation

### Énoncé (source, §144–173)
Classe `Climat` (température ressentie, vent, humidité, indice UV, couverture nuageuse, pluie, état, date/heure). Classes `Extract` (scraping de weather.com), `Transform` (formatage, setters, une instance par jour/heure), `Loading` (stockage en base, table `Climat`), test ; interface graphique (ville, date, lancer le scraping, compte rendu, chargement en base, affichage `JTable`), puis classe `Visu` avec courbe chronologique et JFreeChart.

### Pistes de conception (non traité)
```text
Climat { int ressenti, vent, humidite, indiceUV, nuages, pluie; String etat; LocalDateTime dateHeure; }
Extract { Climat fetch(String ville); }
Transform { Climat nettoyer(RawData brut); }
Loading { void save(Climat c); List<Climat> read(); }
Visu { JFreeChart courbe(List<Climat> donnees, String parametre); }
```
**IDE recommandé** : séparer Extract / Transform / Loading (ETL) et une couche DAO. **Contrôles** : valeurs numériques positives, plage UV 0–11+, date cohérente. **UI** : `JTable` avec `TableModel` non éditable ; JFreeChart (`ChartFactory.createXYLineChart`).

### État et vérification
- **Non traité** : conception seulement. Dépend de weather.com, d'une base de données et de JFreeChart, hors du cours fourni.

---

## Bilan TD2

| Point | Constat |
|---|---|
| Corrigés officiels | **aucun** dans les sources |
| Solutions complètes existantes | Ex.1, 2, 3, 4 (fichiers Java **compilés et exécutés** sous JDK 26) |
| Exercices non traités | Ex.5, 6, 7 (GUI/JDBC/scraping) |
| Technologies manquantes dans le cours | Swing, JDBC, Jsoup, JFreeChart |
| À faire avant publication | compiler et exécuter les Ex.1–4, puis décider d'un périmètre pour les Ex.5–7 |
