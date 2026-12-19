public class Ex5Crashable {
    public static void main(String[] args) {
        Ambulance am = new Ambulance();
        am.setVitesse(120); am.setGyrophare(true); am.setMalade("Ali");
        am.crash();
        System.out.println(am.getVitesse() + " " + am.isGyrophare() + " " + am.getMalade());
        Jet j = new Jet(); j.vol(); j.crash();
        Planeur p = new Planeur(); p.vol();
    }
}
interface Crashable { void crash(); }
class Voiture implements Crashable {
    private boolean estDemare; private int puissance; private double vitesse;
    public Voiture() {}
    public Voiture(int puissance) { this.puissance = puissance; }
    public int getPuissance() { return puissance; }
    public double getVitesse() { return vitesse; }
    public boolean isDemare() { return estDemare; }
    public void demare(boolean d) { this.estDemare = d; }
    public void setVitesse(double v) { this.vitesse = v; }
    @Override public void crash() { System.out.println("Voiture en crash"); }
}
class VehiculePrioritaire extends Voiture {
    private boolean gyrophare;
    public boolean isGyrophare() { return gyrophare; }
    public void setGyrophare(boolean g) { this.gyrophare = g; }
}
class Ambulance extends VehiculePrioritaire {
    private String malade;
    public String getMalade() { return malade; }
    public void setMalade(String m) { this.malade = m; }
}
class Avion implements Crashable {
    protected int altitude;
    public void vol() { System.out.println("Vol"); }
    public void crash() { System.out.println("Avion en crash"); }
}
class Planeur extends Avion {
    @Override public void vol() { System.out.println("Planeur"); }
    @Override public void crash() { System.out.println("Planeur en crash"); }
}
class Jet extends Avion {
    @Override public void vol() { System.out.println("Jet"); }
    @Override public void crash() { System.out.println("Jet en crash"); }
}
