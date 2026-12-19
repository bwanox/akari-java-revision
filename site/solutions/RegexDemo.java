import java.util.regex.*;
public class RegexDemo {
    public static void main(String[] a) {
        System.out.println("abc123".matches("[a-zA-Z0-9]+"));
        System.out.println("user@mail.ma".matches("[\\w.+-]+@[\\w-]+\\.[\\w.]+"));
        System.out.println("12/03/2026".matches("\\d{2}/\\d{2}/\\d{4}"));
        Pattern p = Pattern.compile("\\d+");
        Matcher m = p.matcher("a1b22c333");
        while (m.find()) System.out.print(m.group() + " ");
        System.out.println();
        String[] parts = "a,b,c".split(",");
        System.out.println(java.util.Arrays.toString(parts));
    }
}
