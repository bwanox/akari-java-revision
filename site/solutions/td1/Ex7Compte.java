public class Ex7Compte {
    public static void main(String[] args) {
        Compte c1 = new Compte("Driss Bendriss", 1000);
        Compte c2 = new Compte("Maryam Bendriss", 50000);
        c2.setDebitMax(6000); c2.setDecouvertMax(5000);
        System.out.println(c1); System.out.println(c2);
        c1.debiter(300); c2.debiter(600); c1.crediter(500);
        System.out.println(c1); System.out.println(c2);
        c2.virement(c1, 1000);
        System.out.println(c1); System.out.println(c2);
        System.out.println("c1 à découvert ? " + c1.estADecouvert());
    }
}
class Compte {
    private static int nb = 0;
    private final int numero; private final String titulaire;
    private double solde; private double decouvertMax = 800; private double debitMax = 1000;
    public Compte(String titulaire, double soldeInitial) {
        this.numero = ++nb; this.titulaire = titulaire; this.solde = soldeInitial;
    }
    public void setDecouvertMax(double d) { this.decouvertMax = d; }
    public void setDebitMax(double d) { this.debitMax = d; }
    public void crediter(double montant) { if (montant > 0) solde += montant; }
    public boolean debiter(double montant) {
        if (montant <= 0 || montant > debitMax) return false;
        if (solde - montant < -decouvertMax) return false;
        solde -= montant; return true;
    }
    public boolean virement(Compte cible, double montant) {
        if (!debiter(montant)) return false; cible.crediter(montant); return true;
    }
    public boolean estADecouvert() { return solde < 0; }
    @Override public String toString() {
        return "n" + numero + " " + titulaire + " solde=" + solde
             + (estADecouvert() ? " (à découvert)" : "");
    }
}
