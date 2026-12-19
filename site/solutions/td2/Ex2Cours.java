import java.util.*;
public class Ex2Cours {
    public static void main(String[] args) {
        Cours<Integer> c = new Cours<>("Mathématiques");
        c.ajouterEtudiant(1, "Ali");
        c.ajouterEtudiant(2, "Sara");
        System.out.println("--- après ajouts");
        c.afficherEtudiants();
        c.supprimerEtudiant(1);
        System.out.println("--- après suppression de l'id 1");
        c.afficherEtudiants();
    }
}
class Cours<T> {
    private final String nom;
    private final List<Etudiant> etudiants = new ArrayList<>();
    Cours(String nom) { this.nom = nom; }
    class Etudiant {
        final T id; final String nom;
        Etudiant(T id, String nom) { this.id = id; this.nom = nom; }
        @Override public String toString() { return id + " - " + nom; }
    }
    void ajouterEtudiant(T id, String nom) { etudiants.add(new Etudiant(id, nom)); }
    void afficherEtudiants() { etudiants.forEach(e -> System.out.println(e)); }
    void supprimerEtudiant(T id) { etudiants.removeIf(e -> e.id.equals(id)); }
}
