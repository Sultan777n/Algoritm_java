import java.util.Scanner;

public class example6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String num1 = in.next();
        String num2 = in.next();
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < num1.length(); i++) {
            if (num1.charAt(i) == num2.charAt(i)) {
                result.append('0');
            } else {
                result.append('1');
            }
        }
        System.out.println(result.toString());
    }
}
