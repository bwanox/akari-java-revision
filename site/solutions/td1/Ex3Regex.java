public class Ex3Regex {
    public static void main(String[] args) {
        System.out.println("abc123".matches("[a-zA-Z0-9]+"));                 // 1
        System.out.println("user@mail.ma".matches(
            "[\\w.+-]+@[\\w-]+\\.[\\w.]+"));                          // 9
        System.out.println("12/03/2026".matches("\\d{2}/\\d{2}/\\d{4}")); // 10
        System.out.println("123".matches("\\d+") && "12.5".matches("\\d+\\.\\d+")); // 12
    }
}
