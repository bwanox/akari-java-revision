import java.util.*;
public class Ex6Elus {
    public static void main(String[] args) {
        Elu e = new Elu("John", "Doe");
        Personne a1 = new Personne("Doe", "Jane");
        Personne a2 = new Personne("Smith", "Bob");
        e.embaucher(a1); e.embaucher(a2);
        e.verserDotation(1000);
        System.out.println("Jane=" + a1.compteBancaire + " Bob=" + a2.compteBancaire);
    }
}
class Personne {
    String nom, prenom;
    int compteBancaire;
    Personne(String nom, String prenom) { this.nom = nom; this.prenom = prenom; this.compteBancaire = 0; }
    void addSous(int montant) { this.compteBancaire = this.compteBancaire + montant; }
}
class Elu extends Personne {
    List<Personne> assistants = new ArrayList<>();
    Elu(String n, String p) { super(n, p); }
    void embaucher(Personne a) { assistants.add(a); }
    void licencier(Personne a) { assistants.remove(a); }
    void verserDotation(int somme) {
        if (assistants.isEmpty()) return;
        int part = somme / assistants.size();
        for (Personne a : assistants) a.addSous(part);
    }
}
