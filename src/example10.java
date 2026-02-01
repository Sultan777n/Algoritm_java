import java.util.Scanner;
public class example10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String prm = scanner.nextLine();
        if (prm.contains("H") || prm.contains("Q") || prm.contains("9") || prm.contains("+")) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
