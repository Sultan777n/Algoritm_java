import java.util.Scanner;

public class Codef3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long n = in.nextLong();
        int[] billVal = {100, 20, 10, 5, 1};
        int minB = 0;
        for (int b : billVal) {
            minB += (int) (n / b);
            n %= b;
        }
        System.out.println(minB);
    }
}
