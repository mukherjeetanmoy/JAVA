import java.util.Scanner;
public class ex3 {
    public static int reverse(int no){
        int r=0;
        while(no>0){
            int d=no%10;
            r=r*10+d;
            no=no/10;
        }
        return r;
    }
    public static void main(String[] args)
    {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter a number ");
        int n=sc.nextInt();
        
         int rs= reverse(n);
        System.out.println("result "+rs);
    }
}