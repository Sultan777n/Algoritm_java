import java.util.Scanner;

public class Code_for1{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        in.nextLine();

        for (int i = 0; i < t; i++) {
            String b = in.nextLine();
            String a = findAFromB(b);
            System.out.println(a);
        }
    }
    public static String findAFromB(String b) {
        StringBuilder a = new StringBuilder();
        a.append(b.charAt(0));

        for (int i = 1; i < b.length() - 1; i += 2) {
            a.append(b.charAt(i));
        }

        if (b.length() % 2 == 0) {
            a.append(b.charAt(b.length() - 1));
        }

        return a.toString();
    }
}