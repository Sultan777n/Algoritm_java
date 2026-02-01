import java.util.Arrays;
import java.util.Scanner;

public class Codef6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String guestName = in.nextLine();
        String hostName = in.nextLine();
        String letsPile = in.nextLine();
        String combinedNames = guestName + hostName;
        char[] combinedNamesArray = combinedNames.toCharArray();
        char[] letsPileArray = letsPile.toCharArray();
        Arrays.sort(combinedNamesArray);
        Arrays.sort(letsPileArray);
        if (Arrays.equals(combinedNamesArray, letsPileArray)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
