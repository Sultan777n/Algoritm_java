import java.util.Scanner;

public class Code_for3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        for (int i = 0; i < t; i++) {
            int x = in.nextInt();
            int digit = x % 10;
            int length = (int) Math.log10(x) + 1;
            int presSany = (digit - 1) * 10;
            presSany += (length * (length + 1) / 2);
            System.out.println(presSany);
        }
    }
}
