import java.util.Scanner;

public class Code_for9  {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        boolean isColor = false;
        for (int i = 0; i < n; i++) {
            String row = in.next();
            if (row.contains("C") || row.contains("M") || row.contains("Y")) {
                isColor = true;
                break;
            }
        }
        if (isColor) {
            System.out.println("#Color");
        } else {
            System.out.println("#Black&White");
        }
    }
}
