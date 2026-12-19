public class Ex1VoiturePile {
    public static void main(String[] args) {
        Voiture v = new Voiture();
        v.roule(2);
        v.roule(5);
    }
}
class Voiture {
    private class Pile {
        private int unite = 3;
        boolean vide() { return unite <= 0; }
        void consommer() { if (!vide()) unite--; }
    }
    private final Pile pile = new Pile();
    private int compteurConso = 0;
    void roule(int n) {
        for (int i = 0; i < n; i++) {
            if (pile.vide()) { System.out.println("Pile vide : arrêt"); return; }
            pile.consommer(); compteurConso++;
        }
        System.out.println("Roulé, unités consommées : " + compteurConso);
    }
}
