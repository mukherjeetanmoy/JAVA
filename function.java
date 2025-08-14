
import java.util.Scanner;

public class function {
    public static void main (String[] args){
        sum();
       int ans= sum2();
       System.out.println(ans);

       String message=greet();
       System.out.println(message);
    }
    static int sum2 () {
        Scanner input =new Scanner(System.in);
        System.out.println("enter a num");
        int num1=input.nextInt();
        System.out.println("enter another num");
        int num2=input.nextInt();
        return num1+num2;
    }

   static String greet(){
    String msg="how are you";
    return msg;
   }

    static void sum(){
        Scanner input =new Scanner (System.in);
        System.out.println("enter 2 number :");
        int a=input.nextInt();
        int b=input.nextInt();
        int sum=a+b;

        System.out.println("the sum is :"+sum );

    }
}
