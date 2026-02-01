import java.util.Scanner;

public class Codef2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String in = scanner.nextLine();
        String res = fixCapsLock(in);
        System.out.println(res);
    }
    public static String fixCapsLock(String s) {
        if (s.length() <= 1) {
            return s;
        }
        char firstChar = s.charAt(0);
        char secondChar = s.charAt(1);
        if (Character.isUpperCase(firstChar) && Character.isUpperCase(secondChar)) {
            return Character.toLowerCase(firstChar) + s.substring(1);
        } else if (Character.isLowerCase(firstChar) && Character.isUpperCase(secondChar)) {
            return Character.toUpperCase(firstChar) + s.substring(1);
        } else {
            return firstChar + s.substring(1);
        }
    }
}
