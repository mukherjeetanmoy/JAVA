
import java.util.Arrays;

public class Search_in_2darray {
    public static void main(String[] args) {
        int arr[][]={
            {33,45,67},
            {12,3,7},
            {90,67,8,22},
            {34,52,94,1}
        };
        int [] ans=search(arr,100);
        System.out.println(Arrays.toString(ans));
    }
    static int[] search(int[][] arr ,int target) //here we are returning an array of integers
    {
        if (arr[0][0]==0) {
            return new int[]{-1};// if the array is empty, we return an array with -1 by creating a new array dynamically
        }
        else{
            for (int i = 0; i < arr.length; i++) {
                for (int j = 0; j < arr[i].length; j++) {
                    if (arr[i][j]==target) {
                        return new int[]{i,j};// if the target is found, we return the indices as an array dynamically creating a new array 
                    }
                }
            }
             return new int[]{-1};
        }
    }
}
