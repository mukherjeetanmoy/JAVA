
import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.print("Enter the number of terms in the Fibonacci sequence: ");
        int n=input.nextInt();
        int sum=0;
        int a=0;
        int b=1;
        for (int i = 3; i <= n; i++) {
            sum=a+b;
            a=b;
            b=sum;
        }
        System.out.println(sum);
    }
}
