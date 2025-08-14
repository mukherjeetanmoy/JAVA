import  java.util.*;
public class ex2_bootcamp {
    public static int calsum(int no){
        int s=0;
        while(no>0){
            int r=no%10;
            s=s+r;
            no=no/10;
        }
        return s;
    }
    public static void main(String[] args)
    {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter a number ");
        int n=sc.nextInt();
        
         int rs= calsum(n);
        System.out.println("result "+rs);

    }
}

