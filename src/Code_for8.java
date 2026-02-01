import java.util.ArrayList;
import java.util.Scanner;
public class Code_for8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<Integer> jai_sandar = new ArrayList<>();
        // Начнем с наименьшего простого числа (2) и будем вычитать его из n
        // пока n больше 1, затем переходить к следующему простому числу
        int san = 2;
        while (n > 1) {
            if (Jai_san(san)) {
                if (n >= san) {
                    jai_sandar.add(san);
                    n -= san;
                }
            }
            san++;
        }
        System.out.println(jai_sandar.size());
        for (int jai_san: jai_sandar) {
            System.out.print(jai_san + " ");
        }
    }
    private static boolean Jai_san(int num) {
        if (num <= 1) {
            return false;
        }
        if (num <= 3) {
            return true;
        }
        if (num % 2 == 0 || num % 3 == 0) {
            return false;
        }
        for (int i = 5; i * i <= num; i += 6) {
            if (num % i == 0 || num % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }
}
