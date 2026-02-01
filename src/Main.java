//cортировка по местами
public class Main {
    public static void main(int[] srtArr) {
        int j;
        for (int i = 1;i < srtArr.length; i++) {
            int value = srtArr[i];
            for (j = i; j > 0 && value < srtArr[j - 1]; j--) {
                srtArr[j] = srtArr[j - 1];
            }
            srtArr[j] =value ;
        }
    }

    public static void main(String args[]) {
        int[] srtArr = {12, 6, 4, 1, 15, 10};
        main(srtArr);
        for(int i = 0; i < srtArr.length; i++){
            System.out.print(srtArr[i] + " ");
        }
    }
}