import java.util.Scanner;

public class Code_for2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int maxBalance = n;
        if (n < 0) {
            int lastDigit = n / 10;
            int secondLastDigit = (n / 100) * 10 + n % 10;
            maxBalance = Math.max(lastDigit, secondLastDigit);
        }
        System.out.println(maxBalance);
    }
}