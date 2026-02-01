import java.util.Scanner;
public class Audit_number6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt(); // 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144
        int sum = fibon(n);
        System.out.println(n + "-ші элемент: " + sum);
    }
    public static int fibon(int n) {
        if (n <= 1) {
            return n;
        } else {
            return fibon(n - 1) + fibon(n - 2); // 55+89=144
        }
    }
}
