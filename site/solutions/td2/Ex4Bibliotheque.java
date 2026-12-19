import java.util.*;
public class Ex4Bibliotheque {
    public static void main(String[] args) {
        Bibliotheque b = new Bibliotheque();
        b.ajouterLivre("Littérature", "Guerre et Paix", "Tolstoï", 1869);
        b.ajouterLivre("Littérature", "1984", "Orwell", 1949);
        b.ajouterLivre("Science", "Cosmos", "Sagan", 1980);
        b.afficherLivres();
        b.supprimerLivre("Littérature", "1984");
        b.trierLivresParAnnee("Littérature");
        System.out.println("--- après suppression + tri");
        b.afficherLivres();
    }
}
class Bibliotheque {
    private final Map<String, ArrayList<Livre>> categories = new HashMap<>();
    class Livre {
        final String titre, auteur; final int annee;
        Livre(String t, String a, int y) { titre = t; auteur = a; annee = y; }
        @Override public String toString() { return titre + " (" + annee + ")"; }
    }
    void ajouterLivre(String c, String t, String a, int y) {
        categories.computeIfAbsent(c, k -> new ArrayList<>()).add(new Livre(t, a, y));
    }
    void supprimerLivre(String c, String t) {
        ArrayList<Livre> l = categories.get(c);
        if (l != null) l.removeIf(x -> x.titre.equals(t));
    }
    void trierLivresParAnnee(String c) {
        ArrayList<Livre> l = categories.get(c);
        if (l != null) l.sort(Comparator.comparingInt(x -> x.annee));
    }
    void afficherLivres() { categories.forEach((c, l) -> System.out.println(c + " : " + l)); }
}
