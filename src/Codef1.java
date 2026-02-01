import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

    public class Codef1 {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            String in = scanner.nextLine();
            int res = countbiregeiArip(in);
            System.out.println(res);
        }

        public static int countbiregeiArip(String s) {
            Set<Character> biregeiArip = new HashSet<>();
            int i = 0;
            int totalbiregeiArip = 0;

            while (i < s.length()) {
                if (s.charAt(i) == '{') {
                    int j = i + 1;
                    while (s.charAt(j) != '}') {
                        j++;
                    }
                    totalbiregeiArip += countbiregeiArip(s.substring(i + 1, j));
                    i = j + 1;
                } else if (Character.isLetter(s.charAt(i))) {
                    biregeiArip.add(s.charAt(i));
                    i++;
                } else {
                    i++;
                }
            }

            return totalbiregeiArip + biregeiArip.size();
        }
    }
