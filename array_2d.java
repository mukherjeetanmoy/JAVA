
import java.util.Arrays;
import java.util.Scanner;

public class array_2d {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        
        int[][] arr=new int[4][3];// represents arr[row][column]
        //row value is mendatory and column value is optional

        for (int row= 0; row < arr.length; row++) {
            for (int column = 0; column < arr[row].length; column++) {
                arr[row][column]=input.nextInt();
            }
        }

        for (int[] is : arr) {
            for (int i : is) {
                System.out.print(i + " ");
            }
            System.out.println(); // to print a new line after each row

        }
        //printing the array using Arrays.toString() method
        for (int row = 0; row < arr.length; row++) {
            System.out.println("method 2 :"+ Arrays.toString(arr[row]));
        }
        //printing the array using Arrays.deepToString() method
        System.out.println("method 3 :" + Arrays.deepToString(arr));    

        for (int[] is : arr) {
                System.out.println(Arrays.toString(is));
        }
    }
}
