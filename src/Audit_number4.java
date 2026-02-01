import java.util.Scanner;

public class Audit_number4 {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int num = in.nextInt();
            int res = findSum(num);
            System.out.println("Санның цифрларының қосындысы: " + num + ": " + res);
        }
        public static int findSum(int num) {
            if (num < 10) {
                return num;
            } else {
                int lastDig = num % 10;
                int sum = findSum(num / 10);
                return lastDig + sum;
            }
        }
}
