
import java.util.Scanner;


public class java_ex1 {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter a tempareture in celcius :");
        float tempC=input. nextFloat();
        float tempf= (tempC*9/5)+32;
        System.out.println("the temp in F : "+tempf);
        

    }
}