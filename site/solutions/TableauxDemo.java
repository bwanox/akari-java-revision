import java.util.Arrays;
public class TableauxDemo {
    public static void main(String[] args) {
        int[] t = {5, 2, 9};
        Arrays.sort(t);
        System.out.println(Arrays.toString(t));
        int[] copie = Arrays.copyOf(t, t.length);
        int[][] m = new int[2][3];
        System.out.println(m.length + "x" + m[0].length + " copie=" + copie.length);
    }
}
