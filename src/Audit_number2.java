import java.util.Scanner;

public class Audit_number2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        System.out.print("Тізбек:");
        Posledav_pechati(n);
    }
    public static void Posledav_pechati(int n) {
        if (n > 0) {
            Posledav_pechati(n - 1);
            System.out.print(n + " ");
        }
    }
}

