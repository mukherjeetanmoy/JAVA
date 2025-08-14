
import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        System.out.println("enter a word to check palindrome :");
        Scanner sc= new Scanner(System.in);
        String str= sc.next();
        boolean isPalindrome = checkPalindrome(str);
        System.out.println("Is the string \"" + str + "\" a palindrome? " + isPalindrome);
    }
    static boolean checkPalindrome(String str){
        boolean check=true;
        str = str.toLowerCase();
        int left=0;
        int right=str.length()-1;
        while (left<=right) {
            if (str.charAt(left)!=str.charAt(right)) {
                check=false;
                break;
            }
            else{
                left++;
                right--;
            }
            
        }
        return check;


    }
}
