import java.util.Arrays;
import java.util.Scanner;

public class example2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] monet = new int[n];
        for (int i = 0; i < n; i++) {
            monet[i] = in.nextInt();
        }
        Arrays.sort(monet);
        int totalSum = 0;  //totalSum-общая сумма
        for (int i = 0; i < n; i++) {
            totalSum += monet[i];
        }
        int halfSum = totalSum / 2; //halfSum-жарты сома
        int currentSum = 0;        //currentSum-Текущее значение
        int count = 0;
        for (int i = n - 1; i >= 0; i--) {
            currentSum += monet[i];
            count++;
            if (currentSum > halfSum) {
                break;
            }
        }
        System.out.println(count);
    }
}

