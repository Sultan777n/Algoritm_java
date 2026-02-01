import java.util.Scanner;

public class shifirlau {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("1 - Шифрлау, 2 - Дешифрлау:");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {
            System.out.println("Шифрлау үшін текстті енгізіңіз:");
            String plaintext = scanner.nextLine();
            System.out.println("Кілтін енгізіңіз:");
            int shift = scanner.nextInt();
            String encryptedText = encrypt(plaintext, shift);
            System.out.println("Шифрланған мәтін: " + encryptedText);
        } else if (choice == 2) {
            System.out.println("Дешифрлау үшін шифрланған мәтінді енгізіңіз:");
            String encryptedText = scanner.nextLine();
            System.out.println("Кілтін енгізіңіз:");
            int shift = scanner.nextInt();
            String decryptedText = decrypt(encryptedText, shift);
            System.out.println("Дешифрланған мәтін: " + decryptedText);
        } else {
            System.out.println("Таңдау дұрыс емес.");
        }
    }

    public static String encrypt(String plaintext, int shift) {
        StringBuilder result = new StringBuilder();

        for (char character : plaintext.toCharArray()) {
            if (Character.isLetter(character)) {
                char shiftedChar = (char) (((character - 'a' + shift) % 26) + 'a');
                result.append(shiftedChar);
            } else {
                result.append(character);
            }
        }

        return result.toString();
    }

    public static String decrypt(String encryptedText, int shift) {
        // Дешифрлау алгоритмын іске асыру үшін encrypt функциясының керекпіні кейін өзгертуіңіз керек
        return encrypt(encryptedText, 26 - shift);
    }
}

