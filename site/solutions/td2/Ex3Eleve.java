import java.util.*;
public class Ex3Eleve {
    public static void main(String[] args) {
        Eleve e = new Eleve("Sophie");
        e.ajouterNote(10); e.ajouterNote(20); e.ajouterNote(15);
        System.out.println(e + " moyenne=" + e.getMoyenne());
        e.ajouterNote(-5);   // borné à 0
        e.ajouterNote(25);   // borné à 20
        System.out.println("après bornes : " + e.getListeNotes() + " moyenne=" + e.getMoyenne());
        Eleve vide = new Eleve(" vide");
        System.out.println(vide + " (aucune note)");
    }
}
class Eleve {
    private String nom; private ArrayList<Integer> listeNotes = new ArrayList<>();
    private double moyenne = 0;
    public Eleve(String nom) { this.nom = nom; }
    public double getMoyenne() { return moyenne; }
    public String getNom() { return nom; }
    public ArrayList<Integer> getListeNotes() { return listeNotes; }
    public void ajouterNote(int note) {
        int n = Math.max(0, Math.min(20, note));
        listeNotes.add(n);
        moyenne = (moyenne * (listeNotes.size() - 1) + n) / listeNotes.size();
    }
    @Override public String toString() { return nom + " (" + moyenne + ")"; }
}
