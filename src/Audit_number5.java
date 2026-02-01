import java.util.Scanner;
public class Audit_number5 {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int san1 = in.nextInt();
            int san2 = in.nextInt();
            int res = sum(san1,san2);
            System.out.println(san1 + " және " + san2 + " сандардың суммасы: " + res);
        }
        public static int sum(int san1, int san2) {
            if (san2 == 0) {
                return san1;
            } else {
                return sum(san1 + 1, san2 - 1);
            }
        }
}
