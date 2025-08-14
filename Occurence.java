
import java.util.Scanner;

public class Occurence {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter a element where 3 comes more than one time : ");
        int n=input.nextInt();
         int count=0;

         while (n>0) {
            int last=n%10;
            if (last==3) {
                count=count+1;
            }
            n=n/10;
         }
        System.out.println("here 3 comes "+ count + " times."); 

    }
}
