import java.util.Scanner;

public class Codef7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] scor = new int[n];

        for (int i = 0; i < n; i++) {
            scor[i] = in.nextInt();
        }

        int supers = 0;
        int maxScore = scor[0];
        int minScore = scor[0];

        for (int i = 1; i < n; i++) {
            if (scor[i] > maxScore) {
                maxScore = scor[i];
                supers++;
            } else if (scor[i] < minScore) {
                minScore = scor[i];
                supers++;
            }
        }

        System.out.println(supers);
    }
}
