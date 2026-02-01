import java.util.Scanner;
import java.lang.Math;

public class example {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long n = in.nextLong();
        long res = (long)Math.ceil((double)n / 2.0);
        if (n % 2 == 1) {
            res = -res;
        }

        System.out.println(res);
    }
}

//import java.util.Scanner;
//
//public class example {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        long n = scanner.nextLong();
//        long result;
//        if (n % 2 == 0) {
//            result = (-1 + n) * (n / 2);
//        } else {
//            result = (-1 + (n - 1)) * ((n + 1) / 2);
//        }
//        System.out.println(result);
//    }
//}
