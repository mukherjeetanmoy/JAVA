
import java.util.Scanner;

public class greatest_num{
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.print("enter 4 intergers :");
        int a=in.nextInt();
         int b=in.nextInt();
          int c=in.nextInt();
           int d=in.nextInt();
        int max1=Math.max(a,b); //this function can take only 2 integers 
        System.out.println(max1);
        int max2=Math.max(c,d);
        System.out.println(max2);
        System.out.println(Math.max(max1,max2)); 


    }
}
