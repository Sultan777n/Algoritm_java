public class Vybor {
    public static void vyborSort(int[] srtArr) {
        for (int i = 0; i < srtArr.length; i++) {
            int pos = i;
            int min = srtArr[i];
            //цикл выбора наименьшего элемента
            for (int j = i + 1; j < srtArr.length; j++) {
                if (srtArr[j] < min) {
                    //pos - индекс наименьшего элемента
                    pos = j;
                    min = srtArr[j];
                }
            }
            srtArr[pos] = srtArr[i];
            //меняем местами наименьший с sortArr[i]
            srtArr[i] = min;
        }
    }
    public static void main(String args[]) {
        int[] sortArr = {12, 6, 4, 1, 15, 10};
        vyborSort(sortArr);
        for(int i = 0; i < sortArr.length; i++){
            System.out.print(sortArr[i] + "\n");
        }
    }
}
