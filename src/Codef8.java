import java.util.Scanner;
public class Codef8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x1 = scanner.nextInt();
        int x2 = scanner.nextInt();
        int x3 = scanner.nextInt();
        int x4 = scanner.nextInt();
        int a = x2-x4;
        int b = x2 - x3;
        int c = x2 - x1;                            //3 6 5 4
        System.out.println(a + " " + b + " " + c);  //2 1 3
    }
}


//public class Codef8 {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        int a = in.nextInt();
//        int b = in.nextInt();
//
//        int days = Math.min(a, b);
//        int remain = Math.abs(a - b);
//
//        int daysWithSameSocks = remain / 2;
//
//        System.out.println(days + " " + daysWithSameSocks);
//    }
//}

//public class Codef8 {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        int n = in.nextInt();
//        int k = in.nextInt();
//        int sumMinut = 240 - k;
//        int maxSolved = 0;
//        for (int i = 1; i <= n; i++) {
//            int timeTask = 5 * i;  // Время на решение i-й задачи
//            if (sumMinut >= timeTask) {
//                sumMinut -= timeTask;
//                maxSolved++;
//            } else {
//                break;
//            }
//        }
//        System.out.println(maxSolved);
//    }
//}
