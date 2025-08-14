
import java.util.*;

public class array1{
public static void main(String[] args) {
    
    //array is a collection of similar data types also a collection of reference variables
    //it is a data structure that stores a fixed-size sequential collection of elements of the same data type.
    
    int[] arr; // Declare an array
    arr = new int[5]; // Initialize the array with size 5 in heap memory
    //this is dynamic memory allocation

    int arr1[]={3,4,5,6,77}; // initializing an array with values in static memory
    //this is static memory allocation
 
    //taking input from user
    System.out.println("Enter 5 elements of the array:");
    Scanner input= new Scanner(System.in);
    for (int i = 0; i < arr.length; i++) {
        arr[i]=input.nextInt();
    }
    //printing the array - 1st method
    for (int i = 0; i < arr.length; i++) {
        System.out.print(arr[i] + " ");
    }

     System.out.println(); //to print a new line after the array elements
    //printing the array - 2nd method
    for (int num : arr) {
        System.out.print(num + " "); //num is a temporary variable that holds the value of each element in the array
    }

    System.out.println(); //to print a new line after the array elements
    //printing the array - 3rd method
    System.out.println(Arrays.toString(arr)); //converts the array to a string representation

    //array of strings
    String[] str= new String[5]; // Declare an array of strings
    
    for (int i = 0; i < str.length; i++) {
        str[i]=input.next(); //taking input from user
    }

    for( String value : str){
        System.out.print(value + " "); //printing the array of strings
    }

}}