import java.util.Scanner;
public class Code_for4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        for (int i = 0; i < t; i++) {
            char c = in.next().charAt(0);
            String codeforces = "codeforces";
            if (codeforces.contains(Character.toString(c))) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
