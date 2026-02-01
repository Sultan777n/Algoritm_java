import java.util.Scanner;

public class Codef4{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] num = new int[n];

        for (int i = 0; i < n; i++) {
            num[i] = scanner.nextInt();
        }
        int result = findOddNumber(num, 0, n - 1);
        System.out.println(result);
    }
    public static int findOddNumber(int[] num, int left, int right) {
        if (left == right) {
            return left + 1;
        }
        int mid = (left + right) / 2;
        if ((num[mid] % 2 == 0 && num[mid + 1] % 2 != 0) ||
                (num[mid] % 2 != 0 && num[mid + 1] % 2 == 0)) {
            return mid + 1;
        }
        if (num[mid] % 2 == 0) {
            return findOddNumber(num, mid + 1, right);
        } else {
            return findOddNumber(num, left, mid);
        }
    }
}

