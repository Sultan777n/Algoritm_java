public class Audit_number7 {
    public static void main(String[] args) {
        int[] a = {1, 3, 5, 8, 12, 13, 15, 16, 18, 20, 22, 30, 40, 50, 55, 67};
        int key = 13;
        int res = recursiveBinarySearch(a, key, 0, a.length - 1);
        if (res == -1) {
            System.out.println("Элемент табылмады.");
        } else {
            System.out.println("Элемент " + key + " индексі: " + res);
        }
    }
    public static int recursiveBinarySearch(int[] a, int key, int low, int high) {
        if (low <= high) {
            int middle = low + (high - low) / 2;
            if (a[middle] == key) {
                return middle;
            }
            if (a[middle] < key) {
                return recursiveBinarySearch(a,key, middle + 1, high);
            } else {
                return recursiveBinarySearch(a, key, low, middle - 1);
            }
        }
        return -1;
    }
}
