import java.util.Arrays;
import java.util.Scanner;

public class example7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] a = new int[4];
        for (int i = 0; i < 4; i++) {
            a[i] = scanner.nextInt();
        }
        Arrays.sort(a);
        int minAdd = 1;
        for (int i = 1; i < 4; i++) {
            if (a[i] == a[i - 1]) {
                minAdd++;
                a[i]++;
            }
        }
        System.out.println(minAdd);
    }
}
//import java.util.Scanner;
//import java.util.Arrays;
//
//public class example7 {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        int[] colors = new int[4];
//        for (int i = 0; i < 4; i++) {
//            colors[i] = scanner.nextInt();
//        }
//        Arrays.sort(colors);
//        int minb = 0;
//        for (int i = 1; i < 4; i++) {
//            if (colors[i] == colors[i - 1]) {
//                minb++;
//                colors[i]++;
//        }
//
//        System.out.println(minb);
//    }
//}}
