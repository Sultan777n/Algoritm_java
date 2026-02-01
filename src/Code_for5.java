import java.util.Scanner;
public class Code_for5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        for (int i = 0; i < t; i++) {
            int a = in.nextInt();
            int b = in.nextInt();
            int c = in.nextInt();
            int mediana = a + b + c - Math.min(a, Math.min(b, c)) - Math.max(a, Math.max(b, c));
            System.out.println(mediana);
        }
    }
}
