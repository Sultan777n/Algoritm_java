public class BinarySearch {

    public static void main(String[] args) {
        System.out.println(binarySearch(new int[] {1,3,5,8,12,13,15,16,18,20,22,30,40,50,55,67}, 13));
    }
        public static int binarySearch(int [] a,int key){
            int low = 0;
            int hign = a.length -1;
            while (low <= hign){
                int middle =low+(hign-low)/2;
                if (key < a[middle]){
                    hign=middle-1;
                }
                else if(key>a[middle]){
                    low=middle+1;
                }
                else{
                    return middle;
                }
            }
        return -1;
    }
}