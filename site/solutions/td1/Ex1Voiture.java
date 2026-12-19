public class Ex1Voiture {
    public static void main(String[] args) {
        Voiture v1 = new Voiture("Renault", 180, 120);
        Voiture v2 = new Voiture("Toyota", 200, 150);
        System.out.println(v1);
        System.out.println(v2);
        v1.setVitesse(190);
        System.out.println(v1.getMarque() + " " + v1.getVitesse());
    }
}
class Voiture {
    private static int compteur = 0;
    private final int id;
    private String marque; private double vitesse; private int puissance;
    public Voiture(String marque, double vitesse, int puissance) {
        this.id = ++compteur; this.marque = marque;
        this.vitesse = vitesse; this.puissance = puissance;
    }
    public int getId() { return id; }
    public String getMarque() { return marque; }
    public void setMarque(String m) { this.marque = m; }
    public double getVitesse() { return vitesse; }
    public void setVitesse(double v) { this.vitesse = v; }
    public int getPuissance() { return puissance; }
    public void setPuissance(int p) { this.puissance = p; }
    @Override public String toString() {
        return "Voiture n" + id + " " + marque + " v=" + vitesse + " p=" + puissance;
    }
}
