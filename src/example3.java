import java.util.Scanner;
public class example3{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        in.nextLine();
        String one = in.nextLine();
        int islnd= 1;
        for (int i = 1; i < n; i++) {
            String current = in.nextLine(); //current-текущий
            if (!current.equals(one)) {
                islnd++;
            }
            one = current;
        }
        System.out.println(islnd);
    }
}
