
import java.util.Scanner;

public class prime_number {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the number :");
        int a=input.nextInt();
        System.out.println(isPrime(a));
        

    }
    static boolean isPrime(int n){
        boolean a = true;
        if(n<=1){
            System.out.println("enter a valid number ");
           a=false;
        }
        else{
        for (int i = 2; i < n-1; i++) {
            if(n%i==0){
                a=false ;
                break;
            }
            
        }}
        return a;
    }
}
