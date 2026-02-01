public class Ruikzak {
    public static int ruikzak(int[] salmak, int[] values, int syiymd) {
        int n = salmak.length; //n-количество предметов
        int[][] A = new int[n + 1][syiymd + 1];

        for (int i = 0; i <= n; i++) { //среди первых i предметов
            for (int w = 0; w <= syiymd; w++) { //которые можно упаковать в рюкзак весом не более w
                if (i == 0 || w == 0) {
                    A[i][w] = 0; //A-максимальнaя стоимость предметов
                } else if (salmak[i - 1] <= w) {
                    A[i][w] = Math.max(values[i - 1] + A[i - 1][w -salmak[i - 1]], A[i - 1][w]);
                } else {
                    A[i][w] = A[i - 1][w];
                }
            }
        }
        System.out.println("Кесте:");
        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= syiymd; w++) {
                System.out.print(A[i][w] + " ");
            }
            System.out.println();
        }
        return A[n][syiymd];
    }

    public static void main(String[] args) {
        int[] salmak = {2, 3, 4, 5};
        int[] values = {3, 4, 5, 6};
        int syiymd = 5;

        int max = ruikzak(salmak, values, syiymd);
        System.out.println("Максимальная стоимость: " + max);
    }
}
