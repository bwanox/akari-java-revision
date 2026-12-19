import java.util.Scanner;
public class EntreeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Age : ");
        int age = sc.nextInt();
        System.out.println("Dans 10 ans : " + (age + 10));
        sc.close();
    }
}
