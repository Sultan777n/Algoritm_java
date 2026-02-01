import java.util.Scanner;
public class Audit_number3 {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            System.out.println("Sandi engiz:");
            int san = in.nextInt();
            System.out.println("Darejeni engiz:");
            int dareje = in.nextInt();
            long res = san_darejesi(san, dareje);
            System.out.println(san + "^" + dareje + " = " + res);
        }
        public static long san_darejesi(int san, int dareje) {
            if (dareje == 0) {
                return 1;
            } else {
                return san * san_darejesi(san, dareje - 1);
            }
        }
}
