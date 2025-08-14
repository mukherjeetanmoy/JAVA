import java.util.Scanner;
public class case_check {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("Enter  a string :");
        String in=input.next();
        char ch= in.trim().charAt(0);
        //trim is used to remove leading and trailing spaces
        //charAt(0) is used to get the first character of the string
        System.out.println(ch);

        if (Character.isUpperCase(ch)) {
            System.out.println("The first character is uppercase.");
        } else if (Character.isLowerCase(ch)) {
            System.out.println("The first character is lowercase.");
        } else {
            System.out.println("The first character is neither uppercase nor lowercase.");
        }

        //2nd method
        if (ch>='a'&& ch<='z') {
            System.out.println("The first character is lowercase.");
        } else if (ch>='A' && ch<='Z') {
            System.out.println("The first character is uppercase.");
        } else {
            System.out.println("The first character is neither uppercase nor lowercase.");
            
        }
    
    }
}
