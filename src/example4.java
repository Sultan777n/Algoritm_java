import java.util.Scanner;
public class example4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            int num_pod = in.nextInt();
            a[i] = num_pod;
        }
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[a[i] - 1] = i + 1;
        }
        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }
    }
}

//import java.util.Scanner;
//
//public class example4 {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        int n = scanner.nextInt(); // Количество друзей
//        int[] gifts = new int[n]; // Массив для хранения информации о подарках
//
//        for (int i = 0; i < n; i++) {
//            int recipient = scanner.nextInt(); // Номер друга, который получил подарок
//            gifts[i] = recipient; // Записываем информацию о подарке
//        }
//
//        // Выводим результат
//        for (int i = 0; i < n; i++) {
//            int giver = findGiver(gifts, i + 1); // Ищем друга, который подарил подарок другу i+1
//            System.out.print(giver + " ");
//        }
//    }
//
//    // Функция для поиска друга, который подарил подарок другу с номером recipient
//    public static int findGiver(int[] gifts, int recipient) {
//        int left = 0;
//        int right = gifts.length - 1;
//
//        while (left <= right) {
//            int mid = left + (right - left) / 2;
//            if (gifts[mid] == recipient) {
//                return mid + 1; // Нашли друга, который подарил подарок
//            } else if (gifts[mid] > recipient) {
//                right = mid - 1;
//            } else {
//                left = mid + 1;
//            }
//        }
//
//        return -1; // Если не нашли друга, возвращаем -1
//    }
//}
