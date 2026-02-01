import java.util.Scanner;

public class Code_for10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        while (t > 0) {
            int n = in.nextInt();
            int sum = 0;
            int count1 = 0;
            int count2 = 0;

            for (int i = 0; i < n; i++) {
                int weight = in.nextInt();
                if (weight == 1) {
                    count1++;
                } else {
                    count2++;
                }
                sum += weight;
            }

            if (sum % 2 != 0 || count1 % 2 != 0) {
                System.out.println("NO");
            } else {
                System.out.println("YES");
            }
        }
    }
}
