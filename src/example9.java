import java.util.Scanner;

public class example9 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] lev = new int[n];
        int m = in.nextInt();
        for (int i = 0; i < m; i++) {
            int level = in.nextInt();
            lev[level - 1] = 1;
        }
        int q = in.nextInt();
        for (int i = 0; i < q; i++) {
            int level = in.nextInt();
            lev[level - 1] = 1;
        }

        boolean s = true;
        for (int i = 0; i < n; i++) {
            if (lev[i] != 1) {
                s = false;
                break;
            }
        }
        if (s) {
            System.out.println("I become the guy.");
        } else {
            System.out.println("Oh, my keyboard!");
        }
    }
}
