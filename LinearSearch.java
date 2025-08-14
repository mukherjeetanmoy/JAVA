
import java.util.Arrays;
import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        int[]arr= new int[6];
        input(arr);
        System.out.println(Arrays.toString(arr));
        System.out.println("the elements presents at : "+FindIndex(arr, 5));


    }
    static void input(int[] nums){
        System.out.println("enter the elemnts :");
        Scanner input =new Scanner(System.in);
        for (int i = 0; i < nums.length; i++) {
            nums[i]=input.nextInt();
            
        }
    }
    static int FindIndex(int[] num,int x){
    int index=-1;

   for (var i = 0; i < num.length; i++) {
        if(num[i]==x){
            index=i;
            break;
        }
   }
   return index;
    }
}
