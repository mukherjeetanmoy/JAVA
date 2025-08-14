public class find_even_nums {
    public static void main(String[] args) {
        int[] arr={3,4,5,6,70,8,90};
        System.out.println(CountEven(arr));
    }
    static int CountEven(int[] arr){
        int count=0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]%2==0) {
                count++;
            }
        }
        return count;
    }
}
