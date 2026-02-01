import java.util.Scanner;
public class Code_for7{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        for (int i = 0; i < t; i++) {
            String s = in.next();
            int len = s.length();
            if (len % 2 == 0) {
                int halfLen = len / 2;
                String firstTime = s.substring(0, halfLen);
                String secondTime = s.substring(halfLen);

                if (firstTime.equals(secondTime)) {
                    System.out.println("YES");
                } else {
                    System.out.println("NO");
                }
            } else {
                System.out.println("NO");
            }
        }
    }
}
