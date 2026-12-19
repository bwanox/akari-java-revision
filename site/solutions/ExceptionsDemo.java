public class ExceptionsDemo {
    static void divise(int a, int b) throws ArithmeticException {
        if (b == 0) throw new ArithmeticException("division par zéro");
        System.out.println("Résultat : " + (a / b));
    }
    public static void main(String[] args) {
        try { divise(10, 0); }
        catch (ArithmeticException e) { System.out.println("Attrapée : " + e.getMessage()); }
        finally { System.out.println("finally exécuté"); }
        try { divise(10, 2); }
        catch (ArithmeticException e) { System.out.println("jamais ici"); }
        finally { System.out.println("finally toujours"); }
    }
}
