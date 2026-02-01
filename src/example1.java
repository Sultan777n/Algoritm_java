import java.util.Scanner;

public class example1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int room = 0;
        for (int i = 0; i < n; i++) {
            int p = in.nextInt(); //p-жильцы
            int q = in.nextInt(); //q-вместимость
            if (p < q - 1) {
                room++;
            }
        }
        System.out.println(room);
    }
}
