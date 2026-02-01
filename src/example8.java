import java.util.Scanner;

public class example8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        StringBuilder feel = new StringBuilder(); // Строка для описания чувств

        for (int i = 1; i <= n; i++) {
            feel.append("I ");
            if (i % 2 == 1) {
                feel.append("hate ");
            } else {
                feel.append("love ");
            }
            if (i < n) {
                feel.append("that ");
            }
        }
        feel.append("it");
        System.out.println(feel.toString());
    }
}
