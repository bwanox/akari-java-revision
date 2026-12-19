public class ControlesDemo {
    public static void main(String[] args) {
        String jour = "MARDI";
        switch (jour) {
            case "LUNDI":  System.out.println("Début"); break;
            case "MARDI":  System.out.println("Suite"); break;
            default:       System.out.println("Autre");
        }
        for (int i = 0; i < 7; i++) { if (i % 2 != 0) continue; System.out.print(i + " "); }
        System.out.println();
    }
}
