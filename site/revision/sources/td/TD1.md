# TD1 — Analyse des 10 exercices

> **Source** : `Java - TD1.docx` (10 exercices, 1 image UML à l'Ex.5).
> **Convention** : « TD1 Ex. N, §k » renvoie à l'exercice et au paragraphe de l'extraction (`Java__TD1_dump.txt`).
> **Aucun corrigé officiel n'existe dans les sources** : toutes les solutions ci-dessous sont marquées **Solution proposée**.
> **État** : `complet` (solution existante ou détaillée), `partiel` (pistes + code incomplet), `non traité` (conception seulement).

## Synthèse

| Ex. | Thème | État | Référence du code |
|---|---|---|---|
| 1 | Constructeur / getters / setters / `toString` | complet (solution existante) | `akari-java-course-deliverables/solutions-tests/td1/Ex1Voiture.java` |
| 2 | UML site de vente | partiel (conception) | aucun code |
| 3 | Expressions régulières | complet (solution existante) | `.../td1/Ex3Regex.java` |
| 4 | Chaînes, dates, fichiers, log | partiel (conception + squelette) | ancien brouillon `java-revision-site-20261219-111142/solutions/td1/Ex4Log.java` non vérifié |
| 5 | Héritage / interface `Crashable` | complet (solution existante + UML source) | `.../td1/Ex5Crashable.java` |
| 6 | Héritage / redéfinition (`Elu`) | complet (solution existante) | `.../td1/Ex6Elus.java` |
| 7 | Cahier des charges `Compte` | partiel à complet selon les phases | `.../td1/Ex7Compte.java` |
| 8 | Cahier des charges concessionnaire | non traité (conception) | aucun code |
| 9 | Cahier des charges agence de voyage | non traité (conception) | aucun code |
| 10 | Cahier des charges cabinet de recrutement | non traité (conception) | aucun code |

Les fichiers de `solutions-tests/` sont des solutions proposées. Les neuf fichiers TD1/TD2 ont été **compilés et exécutés avec succès** sous JDK 26 dans cette passe ; les sorties sont consignées dans `akari-java-v2-docs/build/rapport_verification.txt`. Les extraits de code affichés ci-dessous restent des propositions pédagogiques : seul le fichier de `solutions-tests/` est couvert par la vérification.

---

## Exercice 1 — Constructeur / Getter & Setter / `toString`

### Énoncé (source, §0–5)
Définir une classe `Voiture` avec `Id`, `Marque`, `Vitesse`, `Puissance` ; un constructeur qui initialise les attributs avec `Id` auto-incrémenté ; les accesseurs ; `toString()` ; un programme de test.

### Solution proposée
```java
public class Voiture {
    private static int compteur = 0;   // partagé : auto-incrémentation
    private final int id;
    private String marque;
    private double vitesse;
    private int puissance;

    public Voiture(String marque, double vitesse, int puissance) {
        this.id = ++compteur;
        this.marque = marque;
        this.vitesse = vitesse;
        this.puissance = puissance;
    }

    public int getId() { return id; }
    public String getMarque() { return marque; }
    public void setMarque(String marque) { this.marque = marque; }
    public double getVitesse() { return vitesse; }
    public void setVitesse(double vitesse) { this.vitesse = vitesse; }
    public int getPuissance() { return puissance; }
    public void setPuissance(int puissance) { this.puissance = puissance; }

    @Override
    public String toString() {
        return "Voiture{id=" + id + ", marque='" + marque + "', vitesse=" + vitesse
                + ", puissance=" + puissance + "}";
    }
}

class TestVoiture {
    public static void main(String[] args) {
        Voiture v1 = new Voiture("Dacia", 120.5, 75);
        Voiture v2 = new Voiture("Renault", 140.0, 90);
        System.out.println(v1);
        System.out.println(v2); // id différent : auto-incrément
    }
}
```
**Points de correction usuels** : `Id` ne doit pas être modifiable (`final` + pas de setter) ; le compteur doit être `static` ; `toString` doit inclure tous les champs utiles.

### État et vérification
- Solution existante : `Ex1Voiture.java`, **compilée et exécutée avec succès** (JDK 26).
- Sortie constatée : deux voitures avec des `id` distincts, puis modification de la vitesse (voir `build/rapport_verification.txt`).
- Le code affiché ci-dessus est une proposition pédagogique, pas le fichier vérifié.

---

## Exercice 2 — UML d'un site de vente par correspondance

### Énoncé (source, §6–37)
Clients (consommateurs) et magasin. Le consommateur peut passer commande, accéder au catalogue, suivre sa commande, créer un compte (mot de passe + question secrète). Le magasin suit et envoie les commandes, crée et valide les comptes. Le magasinier stocke les produits. Un produit a une référence, un libellé, une quantité, un prix.
Travail : acteurs + cas d'utilisation ; classes + attributs/méthodes + associations ; diagrammes de cas d'utilisation, de classes et de séquence ; puis implémentation avec constructeurs (défaut, arguments, copie), getters/setters, `toString`, `affiche`, classe de test.

### Proposition de conception (non exécutée)
**Acteurs** : Consommateur (client), Magasinier, Administrateur du magasin (valide les comptes).
**Cas d'utilisation** :
- Consommateur : créer un compte, consulter le catalogue, passer une commande, suivre une commande.
- Magasinier : gérer le stock (ajouter/mettre à jour les produits).
- Administrateur : valider un compte, suivre toutes les commandes, envoyer les commandes.

**Classes principales** :

| Classe | Attributs | Méthodes |
|---|---|---|
| `Produit` | `reference`, `libelle`, `quantite`, `prix` | getters/setters, `toString`, `affiche` |
| `Client` | `id`, `nom`, `motDePasse`, `questionSecrete`, `reponse`, `valide` | s'authentifier, passer commande |
| `Commande` | `numero`, `date`, `statut`, `lignes` | ajouterLigne, calculerTotal, suivre |
| `LigneCommande` | `produit`, `quantite` | totalLigne |
| `Magasin` | `catalogue`, `commandes`, `clients` | validerCompte, envoyerCommande |
| `Magasinier` | `nom` | stocker(Produit, qte) |

**Associations** : `Client 1 --- 0..* Commande` ; `Commande 1 --- 1..* LigneCommande` ; `LigneCommande * --- 1 Produit` ; `Magasin 1 --- * Produit` ; `Magasin 1 --- * Commande`.

**Diagramme de séquence (passer commande)** : Consommateur → Interface : « commander » ; Interface → ServiceCommande : créerCommande(client) ; ServiceCommande → Stock : vérifierDisponibilité(produit, qte) ; Stock → ServiceCommande : disponible/indisponible ; ServiceCommande → Commande : ajouterLigne ; Commande → ServiceCommande : total ; ServiceCommande → Interface : confirmation ; Interface → Consommateur : afficher récapitulatif.

Un diagramme ASCII suffit pour l'édition :
```text
Consommateur      Interface        ServiceCommande      Stock
     | commander      |                  |                 |
     |--------------->|                  |                 |
     |                |----------------->|                 |
     |                |                  |---------------->|
     |                |                  |<----------------|
     |                |<-----------------|  confirmation   |
     |<---------------|                  |                 |
```

### État et vérification
- **Partiel** : conception proposée uniquement ; aucune implémentation complète des 6 classes n'est fournie ici.
- Les diagrammes sont des **propositions** de l'auteur, pas des diagrammes vus dans la source.

---

## Exercice 3 — Expressions régulières

### Énoncé (source, §39–52)
Écrire un programme Java de vérification de regex pour : caractères limités à `a-z A-Z 0-9` ; un `p` suivi de zéro ou plusieurs `q` ; séquences de lettres minuscules jointes par `_` ; une majuscule suivie de minuscules ; `p` suivi de n'importe quoi puis se terminant par `q` ; un mot contenant `g` ; un mot contenant `g` mais ni au début ni à la fin ; uniquement lettres/chiffres/`_` ; e-mail ; date au format anglais puis français ; mot de passe (8 caractères min., lettres, chiffres, caractère spécial) ; mot uniquement numérique (entier, réel).

### Solution proposée
Table des motifs (chaîne Java telle qu'on l'écrit) :

| Cas | Regex Java | Remarque |
|---|---|---|
| `a-z A-Z 0-9` seulement | `"[a-zA-Z0-9]+"` | `+` = au moins un |
| `p` suivi de `q*` | `"pq*"` | correspond à `p`, `pq`, `pqq`… |
| minuscules jointes par `_` | `"[a-z]+(_[a-z]+)*"` | exactement le motif complet |
| Majuscule + minuscules | `"[A-Z][a-z]+"` | |
| `p` … `q` | `"p.*q"` | `.` ne franchit pas le retour ligne par défaut ; ajouter `(?s)` pour tout |
| contient `g` | `".*g.*"` | ou `Pattern.find()` |
| `g` ni début ni fin | `"^(?!g)(?=.*g).*(?<!g)$"` | lookarounds |
| lettres/chiffres/`_` | `"\\w+"` | en Java `\w` = ASCII par défaut |
| e-mail | `"[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+"` | simplifié (RFC 5322 plus complexe) |
| date française | `"^(0[1-9]|[12]\\d|3[01])/(0[1-9]|1[0-2])/\\d{4}$"` | contrôle des bornes partiel |
| date anglaise | `"^(0[1-9]|1[0-2])/(0[1-9]|[12]\\d|3[01])/\\d{4}$"` | ambiguïté de format |
| mot de passe | `"^(?=.*[A-Za-z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{8,}$"` | 8 min., lettre, chiffre, spécial |
| entier | `"[+-]?\\d+"` | |
| réel | `"[+-]?\\d+([.,]\\d+)?"` | ou `[+-]?(\\d+([.,]\\d*)?|[.,]\\d+)` |

**Nuance date** : une regex valide le *format*, pas la date réelle (31/02 passe). Pour une vraie validation, utiliser `DateTimeFormatter` avec `ResolverStyle.STRICT` et capturer `DateTimeParseException` :
```java
DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/uuuu")
        .withResolverStyle(ResolverStyle.STRICT);
LocalDate.parse("31/02/2020", f); // exception
```

**Squelette de programme** :
```java
import java.util.regex.*;

public class Ex3Regex {
    static boolean verifie(String s, String regex) {
        return Pattern.matches(regex, s);
    }
    public static void main(String[] args) {
        System.out.println(verifie("pq", "pq*"));      // true
        System.out.println(verifie("abc_12", "\\w+")); // true
        System.out.println(verifie("a.b+c@exemple.tn",
            "[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+"));         // true
    }
}
```

### État et vérification
- Solution existante : `Ex3Regex.java`, **compilée et exécutée avec succès** (JDK 26).
- Les motifs ci-dessus sont des propositions raisonnées une par une ; les cas limites (date réelle, e-mail) sont explicitement limités.

---

## Exercice 4 — Chaînes, dates, fichiers, log

### Énoncé (source, §53–63)
Application administrateur réseau :
1. menu Connexion / Déconnexion ; message de succès ;
2. fichier `log.txt` avec date, heure et événement ;
3. parties progressives : connexion/déconnexion + log ; création de compte ; fichier `user.txt` ;
4. application « Tesla » : saisir les informations d'un client (nom, prénom, date de naissance, adresse, ville), les stocker dans un fichier texte/CSV, générer un fichier de félicitations si la date de naissance coïncide avec le jour, avec le nom de l'entreprise ;
5. améliorer avec des regex : noms/adresse/ville = chaînes, date au format `JJ/MM/AAAA`.

### Solution proposée (squelette, non testée)
```java
import java.io.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Ex4Log {
    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    static void ecrire(String fichier, String ligne) {
        try (PrintWriter out = new PrintWriter(
                new FileWriter(fichier, true))) {
            out.println(ligne);
        } catch (IOException e) {
            System.err.println("Erreur fichier : " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String utilisateur = "anonyme";
        boolean connecte = false;
        while (true) {
            System.out.println("1. Connexion  2. Déconnexion  3. Quitter");
            String choix = sc.nextLine();
            String evenement;
            switch (choix) {
                case "1" -> { connecte = true; evenement = "CONNEXION"; }
                case "2" -> { connecte = false; evenement = "DECONNEXION"; }
                case "3" -> { return; }
                default -> { System.out.println("Choix invalide"); continue; }
            }
            String horodatage = LocalDateTime.now().format(FMT);
            ecrire("log.txt", horodatage + " | " + utilisateur + " | " + evenement);
            System.out.println(evenement.equals("CONNEXION")
                    ? "Connexion réussie" : "Déconnexion réussie");
        }
    }
}
```
**Extensions** (comptes, `user.txt`, félicitations Tesla) : ajouter une classe `Client` (`nom`, `prenom`, `naissance`, `adresse`, `ville`), les contrôles regex :
- nom/prénom/ville : `^[\\p{L}][\\p{L} -]*$` ;
- date : `^(0[1-9]|[12]\\d|3[01])/(0[1-9]|1[0-2])/\\d{4}$` puis validation `LocalDate`.

Comparaison anniversaire : `naissance.getDayOfMonth() == LocalDate.now().getDayOfMonth()` et même mois.

### État et vérification
- **Partiel** : le squelette couvre les parties 1–3 ; les parties Tesla/comptes sont des pistes.
- Aucun code de cet exercice n'a été exécuté dans cette passe. Un ancien brouillon existe dans `java-revision-site-20261219-111142/solutions/td1/Ex4Log.java` ; il n'est pas vérifié.

---

## Exercice 5 — Héritage / redéfinition / interface (`Crashable`)

### Énoncé (source, §66–68)
Proposer le code Java du diagramme de classes fourni en image.

### Lecture de l'image source (inspection visuelle de `word/media/image1.png`)
Le diagramme contient :
- `Voiture` : `estDemare: boolean`, `puissance: int`, `vitesse: double` ; `Voiture()`, `Voiture(int)`, `getPuissance()`, `getVitesse()`, `isDemare()`, `demare(boolean)`, `setVitesse(double)`, `crash()` ;
- `VehiculePrioritaire` hérite de `Voiture` : `gyrophare: boolean`, `isGyrophare()`, `setGyrophare(boolean)` ;
- `Ambulance` hérite de `VehiculePrioritaire` : `malade: String`, `getMalade()`, `setMalade(String)` ;
- interface `«interface» Crashable` : `crash()` ;
- `Voiture` et `Avion` réalisent (`implements`) `Crashable` ;
- `Avion` : `# altitude: int`, `vol()` ;
- `Planeur` et `Jet` héritent d'`Avion`.

**Inspection demandée par l'utilisateur** : `Crashable` est réalisée par `Voiture` et `Avion` ; `Planeur` et `Jet` sont des sous-classes. Le diagramme source ne contient **aucune** association d'héritage entre `Voiture` et `Avion` : ce sont deux réalisations distinctes de l'interface.

### Solution proposée (squelette)
```java
interface Crashable { void crash(); }

class Voiture implements Crashable {
    private boolean estDemare;
    private int puissance;
    private double vitesse;

    public Voiture() { this(0); }
    public Voiture(int puissance) { this.puissance = puissance; }

    public int getPuissance() { return puissance; }
    public double getVitesse() { return vitesse; }
    public boolean isDemare() { return estDemare; }
    public void demare(boolean d) { estDemare = d; }
    public void setVitesse(double v) { vitesse = v; }

    @Override public void crash() {
        estDemare = false;
        vitesse = 0;
        System.out.println("Crash de la voiture");
    }
}

class VehiculePrioritaire extends Voiture {
    private boolean gyrophare;
    public boolean isGyrophare() { return gyrophare; }
    public void setGyrophare(boolean g) { gyrophare = g; }
}

class Ambulance extends VehiculePrioritaire {
    private String malade;
    public String getMalade() { return malade; }
    public void setMalade(String m) { malade = m; }
}

class Avion implements Crashable {
    protected int altitude;
    public void vol() { altitude += 100; }
    @Override public void crash() {
        altitude = 0;
        System.out.println("Crash de l'avion");
    }
}

class Planeur extends Avion { }
class Jet extends Avion { }
```
**Point de conception** : `crash()` est déclarée dans l'interface et redéfinie dans les classes qui l'implémentent. `VehiculePrioritaire` et `Ambulance` héritent de `Voiture` et donc aussi de `crash()`.

### État et vérification
- Solution existante : `Ex5Crashable.java`, **compilée et exécutée avec succès** (JDK 26).
- Le diagramme source est la seule référence de structure ; le code ci-dessus en est une proposition directe. La sortie vérifiée montre `Jet` et `Planeur` traités comme des avions (héritage d'`Avion`).

---

## Exercice 6 — Héritage / redéfinition (`Elu`)

### Énoncé (source, §69–85)
À partir de `Personne` (`nom`, `prenom`, `compteBancaire`, `addSous(int)`), écrire :
1. `Elu` : une personne avec un ensemble d'assistants (`Personne`), qui peut embaucher/licencier et répartir équitablement une dotation sur leurs comptes ;
2. `EluMafieux` : n'embauche que les personnes portant le même nom que lui ; répartit équitablement ;
3. `EluEconome` : chaque assistant reçoit au plus 3000 DH, le reste n'est pas dépensé ;
4. `EluEscroc` : a un compte en Suisse ; embauche qui il veut ; chaque assistant reçoit au plus 3000 DH, le reste va sur son compte suisse.

### Solution proposée
```java
import java.util.*;

class Personne {
    String nom, prenom;
    int compteBancaire;
    Personne(String nom, String prenom) {
        this.nom = nom; this.prenom = prenom; this.compteBancaire = 0;
    }
    void addSous(int montant) { compteBancaire += montant; }
}

class Elu extends Personne {
    protected List<Personne> assistants = new ArrayList<>();
    Elu(String nom, String prenom) { super(nom, prenom); }

    public void embaucher(Personne p) { assistants.add(p); }
    public void licencier(Personne p) { assistants.remove(p); }

    public void verserDotation(int somme) {
        if (assistants.isEmpty()) return;
        int part = somme / assistants.size();
        for (Personne p : assistants) p.addSous(part);
    }
}

class EluMafieux extends Elu {
    EluMafieux(String nom, String prenom) { super(nom, prenom); }
    @Override public void embaucher(Personne p) {
        if (nom.equals(p.nom)) super.embaucher(p);
    }
}

class EluEconome extends Elu {
    EluEconome(String nom, String prenom) { super(nom, prenom); }
    @Override public void verserDotation(int somme) {
        if (assistants.isEmpty()) return;
        int part = Math.min(3000, somme / assistants.size());
        for (Personne p : assistants) p.addSous(part);
    }
}

class EluEscroc extends Elu {
    private int compteSuisse;
    EluEscroc(String nom, String prenom) { super(nom, prenom); }
    @Override public void verserDotation(int somme) {
        if (assistants.isEmpty()) { compteSuisse += somme; return; }
        int part = Math.min(3000, somme / assistants.size());
        int distribue = 0;
        for (Personne p : assistants) { p.addSous(part); distribue += part; }
        compteSuisse += somme - distribue;
    }
    public int getCompteSuisse() { return compteSuisse; }
}
```
**Polymorphisme** : `Elu e = new EluMafieux(...); e.embaucher(...)` appelle la version redéfinie. C'est le point clé de l'énoncé (« manipuler comme des élus normaux »).

### État et vérification
- Solution existante : `Ex6Elus.java`, **compilée et exécutée avec succès** (JDK 26) : deux assistants reçoivent 500 chacun pour une dotation de 1000.
- Les règles de répartition (part entière, reste) sont une interprétation : l'énoncé ne précise pas le traitement des arrondis.

---

## Exercice 7 — Cahier des charges `Compte` bancaire

### Énoncé (source, §87–137)
Classe `Compte` : numéro unique auto-attribué (n+1), titulaire non modifiable, solde en dirhams (positif, nul ou négatif), découvert maximal, débit maximal, créditer, débiter, virement, consultation. Contraintes : solde ≥ -découvert max ; un retrait ≤ débit max ; constructeur avec nom seul (solde 0, découvert 800, débit 1000) ou valeurs explicites ; affichage complet. Phases : 1) spécification + diagrammes + implémentation + test ; 2) menu agent + contrôles regex ; 3) journaux transaction/événement + exceptions ; 4) fichier bilan (clients, opérations OK/KO par catégorie).

### Spécification proposée
```text
Compte
- numero: int            (unique, attribué par la banque, non modifiable)
- titulaire: String      (non modifiable après création)
- solde: double
- decouvertMax: double
- debitMax: double
- static compteur: int   (numérotation n+1)

+ Compte(titulaire)
+ Compte(titulaire, solde, debitMax, decouvertMax)
+ crediter(montant)      // montant > 0 ; solde += montant
+ debiter(montant)       // montant > 0 ; montant <= debitMax ; solde - montant >= -decouvertMax
+ virer(Compte dest, montant)
+ estADecouvert(): boolean
+ debitAutorise(): double // min(debitMax, solde + decouvertMax)
+ getNumero(), getTitulaire(), getSolde(), getDecouvertMax(), getDebitMax()
+ toString()
```
**Invariants** : `solde >= -decouvertMax` ; `numero` unique et positif ; `titulaire` non nul et non modifiable ; montants d'opération strictement positifs.

**Exceptions proposées** : `MontantInvalideException`, `DebitDepasseException`, `SoldeInsuffisantException`, `CompteIntrouvableException`.

**Journal** :
- `transaction.log` : date, numéro, titulaire, nature, montant, résultat ;
- `evenements.log` : opérations refusées avec le motif ;
- `bilan.txt` : totaux (clients, opérations, OK, KO par catégorie).

### État et vérification
- Solution existante : `Ex7Compte.java`, **compilée et exécutée avec succès** (JDK 26) : crédit, débit, virement et consultation du découvert fonctionnent sur les scénarios du `main`.
- Les phases 2 à 4 (menu, regex, journaux, exceptions, bilan) ne sont pas garanties complètes dans ce fichier ; les traiter comme **partielles** malgré la compilation réussie.
- Tout code de journalisation proposé doit être testé avec un répertoire d'écriture autorisé.

---

## Exercice 8 — Cahier des charges concessionnaire

### Énoncé (source, §139–197)
Application de gestion d'un atelier de maintenance. Entités : `Voiture` (id auto-incrémenté, marque, matricule, date de production, prix HT), client (id auto, code client, nom, prénom, date de naissance, genre), opération de maintenance (code client, matricule, dates, nature, montant TTC avec TVA 20 %, mode de paiement CASH/CARTE/CHEQUE, agent). Conception demandée (acteurs, cas d'utilisation, classes, diagrammes), implémentation avec constructeurs, getters/setters, `toString`, `affiche`, test, puis méthodes `MCheck` (montants par mois), `QCheck` (quantité par mois), `Prime` (meilleur agent : 2000 DH), héritage/classes abstraites par marque (PORSCHE, FERRARI, MERCEDES, MASERATI), regex et exceptions.

### Proposition de conception (non exécutée)
**Acteurs** : Technicien/Agent de maintenance, Directeur d'agence, Client (accueil).
**Cas d'utilisation** : accueillir client, saisir voiture, saisir opération, consulter tableau de bord, calculer primes, éditer facture.
**Classes** :
- `Personne` (id, nom, prénom, dateNaissance, genre) ;
- `Client extends Personne` (codeClient) ;
- `AgentMaintenance extends Personne` (codeAgent, salaire) ;
- `Voiture` (id, marque, matricule, dateProduction, prixHT) ;
- `Marque` (abstraite) et `Porsche`, `Ferrari`, `Mercedes`, `Maserati` (caractéristiques propres, ex. coefficient de maintenance) ;
- `Maintenance` (id, client, voiture, dateEntree, dateSortie, nature, montantTTC, modePaiement, agent) ;
- `Atelier` (collections de clients, voitures, maintenances) avec `MCheck(mois)`, `QCheck(mois)`, `Prime(mois)`.

**Associations** : `Client 1 --- * Voiture` (ou *..*), `Client 1 --- * Maintenance`, `Voiture 1 --- * Maintenance`, `AgentMaintenance 1 --- * Maintenance`.

**Méthodes de gestion** :
```java
double MCheck(int mois) {   // somme des montants TTC du mois
    return maintenances.stream()
        .filter(m -> m.getDateSortie().getMonthValue() == mois)
        .mapToDouble(Maintenance::getMontantTTC).sum();
}
long QCheck(int mois) {
    return maintenances.stream()
        .filter(m -> m.getDateSortie().getMonthValue() == mois).count();
}
AgentMaintenance prime(int mois) { // agent avec le plus d'opérations
    return maintenances.stream()
        .filter(m -> m.getDateSortie().getMonthValue() == mois)
        .collect(java.util.stream.Collectors.groupingBy(
            Maintenance::getAgent, java.util.stream.Collectors.counting()))
        .entrySet().stream().max(java.util.Map.Entry.comparingByValue())
        .map(java.util.Map.Entry::getKey).orElse(null);
}
```

### État et vérification
- **Non traité** : conception proposée, aucune implémentation complète. Les méthodes ci-dessus sont des esquisses non compilées.
- Diagrammes : propositions de l'auteur.

---

## Exercice 9 — Cahier des charges agence de voyage

### Énoncé (source, §199–238)
Compte rendu de réunion : le service commercial veut une application pour :
- créer des clients (nom, âge, genre, formule, destination, CIN + expiration, passeport alphanumérique 8 caractères + expiration) ;
- saisir des formules (référence numérique, description, ville, dates aller/retour, prix TTC/personne) ;
- saisir la satisfaction des clients (note 1–5, retour texte).
Questions : conception (acteurs, cas d'utilisation, classes, diagrammes) ; implémentation 1 (`Client`, `Formule`, `Satisfaction` avec constructeurs défaut/arguments/copie, getters/setters, `toString`, `affiche`, test) ; implémentation 2 (authentification : interface `Personne` avec `checkLogin()`, classe `Personnel` avec `login`, `password`, `nom`, constructeur avec arguments, message d'erreur si incorrect) ; version avec **exception** au lieu de l'interface.

### Proposition de conception (non exécutée)
**Acteurs** : Responsable prospection, Responsable qualité, Chef de service (personnel authentifié).
**Classes** : `Personne` (interface ou abstraite), `Client extends Personne` (nom, age, genre, formule, destination, cin, expirationCIN, passeport, expirationPasseport), `Formule` (reference, description, ville, dateAller, dateRetour, prixTTC), `Satisfaction` (client, note 1..5, retour), `Personnel implements Personne` (login, password, nom), `Agence` (collections).
**Validation** : passeport `^[A-Za-z0-9]{8}$` ; note entre 1 et 5 ; dates cohérentes.
**Exception proposée** :
```java
class LoginIncorrectException extends Exception {
    LoginIncorrectException(String m) { super(m); }
}
class Personnel {
    private String login, password, nom;
    Personnel(String login, String password, String nom) {
        this.login = login; this.password = password; this.nom = nom;
    }
    void checkLogin(String l, String p) throws LoginIncorrectException {
        if (!login.equals(l) || !password.equals(p))
            throw new LoginIncorrectException("Login ou mot de passe incorrect");
    }
}
```

### État et vérification
- **Non traité** : conception + extraits de code seulement.

---

## Exercice 10 — Cahier des charges cabinet de recrutement

### Énoncé (source, §240–260)
Application de gestion et d'analyse d'annonces d'emploi :
- saisir des référentiels de compétences SoftSkills et HardSkills dans deux fichiers texte, avec contrôle de saisie (normalisation `Java`/`java`/`JAVA`, fautes de frappe) ;
- saisir des offres d'emploi dans `Offre.txt` (numéro, entreprise, date, softskill, hardskill) avec contrôle de la date et des compétences ;
- analyser les offres : nombre par compétence, fichier `analyse.txt` au format `Nom de la compétence | Type | Nombre d'offres` ;
- calculer min, max, moyenne et médiane des compétences demandées, puis refaire ces méthodes avec des bibliothèques.
Conception : cas d'utilisation, classes, séquence, cas de test unitaires.

### Proposition de conception (non exécutée)
**Classes** :
- `Competence` (nom, type `SOFT`/`HARD`) ;
- `Offre` (numero, entreprise, date, softSkill, hardSkill) ;
- `Referentiel` (ensembles de compétences, normalisation et validation) ;
- `Analyse` (comptage par compétence, statistiques) ;
- `FichierService` (lecture/écriture, regex).

**Contrôles proposés** :
- date : `^(0[1-9]|[12]\\d|3[01])/(0[1-9]|1[0-2])/\\d{4}$` + validation `LocalDate` ;
- compétence normalisée : `trim`, suppression des espaces multiples, `equalsIgnoreCase` contre le référentiel ;
- offre : numéro entier > 0, entreprise non vide, compétences présentes dans le référentiel.

**Statistiques** : sur la liste des nombres d'offres par compétence, `min`, `max`, moyenne, médiane (tri puis milieu, ou moyenne des deux milieux si pair). Proposition d'implémentation :
```java
static double mediane(java.util.List<Integer> valeurs) {
    if (valeurs.isEmpty()) return 0;
    java.util.List<Integer> v = new java.util.ArrayList<>(valeurs);
    java.util.Collections.sort(v);
    int n = v.size();
    return (n % 2 == 1) ? v.get(n / 2) : (v.get(n / 2 - 1) + v.get(n / 2)) / 2.0;
}
```

### État et vérification
- **Non traité** : conception et esquisses seulement ; aucune gestion de fichiers complète.
- Aucun test unitaire n'a été écrit dans cette passe.

---

## Bilan TD1

| Point | Constat |
|---|---|
| Corrigés officiels | **aucun** dans les sources |
| Solutions complètes existantes | Ex.1, 3, 5, 6, 7 (fichiers Java **compilés et exécutés** sous JDK 26 ; voir `build/rapport_verification.txt`) |
| Exercices seulement conçus | Ex.2, 8, 9, 10 |
| Exercice partiel | Ex.4 (squelette) |
| Image source | Ex.5 : diagramme UML lu (voir section) |
| À faire avant publication | compiler et exécuter chaque solution, ajouter des tests |
