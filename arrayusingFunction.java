

import java.util.Arrays;
import java.util.Scanner;

public class arrayusingFunction {
    Scanner input =new Scanner(System.in);
    public static void main(String[] args) {
        int[] nums=new int[5]; // Declare an array
        inputarray(nums);
        outputArray(nums);
        System.out.println(Arrays.toString(nums));
        
    }
    static void inputarray(int[] arr){
        System.out.println("enter the lements :");
        Scanner input =new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            arr[i]=input.nextInt();
        }
    }
    static void outputArray(int[] arr){

        for (int i : arr) {
            System.out.print(i+" ");
        }
    }
}
