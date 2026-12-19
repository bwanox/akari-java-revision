public class VariablesDemo {
    enum Jours { LUNDI, MARDI, MERCREDI, JEUDI, VENDREDI, SAMEDI, DIMANCHE }
    public static void main(String[] args) {
        final double TTVA = 0.20;
        Jours repere = Jours.LUNDI;
        System.out.println(TTVA + " " + repere);
        int a = 123; System.out.println(Integer.parseInt("123") + a);
    }
}
