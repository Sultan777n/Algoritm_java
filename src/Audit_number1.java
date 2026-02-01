import java.util.Scanner;

public class Audit_number1 {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int n = in.nextInt();
            long res= factorial(n);
            System.out.println("Факториал " + n + " = " + res);
        }
        public static long factorial(int n) {
            if (n == 1) {
                return 1;
            } else {
                return n * factorial(n - 1);
            }
        }
    }


