public class ClassesDemo {
    public static void main(String[] args) {
        Compte c = new Compte(1000);
        c.crediter(200);
        System.out.println(c.getSolde() + " / total=" + Compte.getNbComptes());
    }
}
class Compte {
    private double solde;
    private static int nbComptes = 0;
    private final int numero;
    public Compte(double s) { nbComptes++; numero = nbComptes; solde = s; }
    public double getSolde() { return solde; }
    public void crediter(double m) { solde += m; }
    public static int getNbComptes() { return nbComptes; }
}
