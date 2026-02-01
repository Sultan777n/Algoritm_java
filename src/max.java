public class max {
    public static void main(String[] args) {
        int[] numbers = {10, 3, 7, 15, 6, 8};
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        System.out.println("Массив ішіндегі максимум: " + max);
    }
}