import java.util.*;
public class day1_bootcamp {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the seat number");
        int sno=sc.nextInt();
        System.out.println("seat no="+sno);
        int r=sno%12;
        switch(r){
            case 0 -> System.out.println("ws");

            case 1 -> System.out.println("ms" );

        }


    }
}
