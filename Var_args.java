
import java.util.Arrays;

public class Var_args {
    public static void main(String[] args) {
        int result =sum(3,4,5,6,7,8);
        
        System.out.println("The sum is: " + result);
    }
    static int sum(int ...v)
    {
        // v is a variable argument, it can take any number of integer arguments
        // It is treated as an array of integers of name v
       int sum=0;
        System.out.println(Arrays.toString(v));// This will print the array representation of the variable arguments
        for(int i = 0; i < v.length; i++) {
            sum= sum + v[i];
        }
        return sum;
    }
    static void sum1(int a,int b,int ...v){

    }
}
