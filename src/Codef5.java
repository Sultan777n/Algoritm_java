import java.util.*;

public class Codef5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        in.nextLine();
        Map<String, Integer> polyhedra = new HashMap<>();
        polyhedra.put("Tetrahedron", 4);
        polyhedra.put("Cube", 6);
        polyhedra.put("Octahedron", 8);
        polyhedra.put("Dodecahedron", 12);
        polyhedra.put("Icosahedron", 20);
        int sumBet = 0;
        for (int i = 0; i < n; i++) {
            String polyhedron = in.nextLine();
            sumBet += polyhedra.get(polyhedron);
        }

        System.out.println(sumBet);
    }
}
