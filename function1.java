
import java.util.Scanner;

public class function1 {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("Enter two numbers :");
        int a=input .nextInt();
         int b=input .nextInt();
         int ans =sum3(a,b);
         System.out.println("the sum is : " + ans);
        
         int ans1=sum3(20,30);
         System.out.println(ans1);
    }
    static int sum3(int a,int b){
        return (a+b);
    }

   
}
