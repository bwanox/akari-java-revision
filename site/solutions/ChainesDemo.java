import java.io.FileWriter;
public class ChainesDemo {
    public static void main(String[] args) throws Exception {
        String s = "Bonjour";
        System.out.println(s.length() + " | " + s.toUpperCase());
        System.out.println(s.substring(0, 4));
        StringBuilder sb = new StringBuilder();
        sb.append("Java").append(" & POO");
        System.out.println(sb);
        System.out.printf("Prix : %.2f DH%n", 12.5);
        try (FileWriter w = new FileWriter("test.txt")) { w.write("ligne"); }
        System.out.println("fichier écrit");
    }
}
