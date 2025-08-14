
import java.util.ArrayList;

public class operators {
   public static void main(String[] args) {
    System.out.println('a');
    System.out.println('a'+'b'); // prints 195, because 'a' is 97 and 'b' is 98 in ASCII
    System.out.println("a"+"b"); // prints ab, because it concatenates the strings
    System.out.println("a"+'b'); // prints ab, because it concatenates the string and char
    System.out.println('a'+"b"); // prints ab, because it concatenates the char and string
    System.out.println(1+2+"3"); // prints 33, because 1 and 2 are added first to get 3, then concatenated with "3"
    System.out.println(1+"2"+3); // prints 123, because 1 is concatenated with "2" to get "12", then "3" is concatenated to get "123"
    System.out.println('a'+1); // prints 98, because 'a' is 97 in ASCII and 1 is added to it
    System.out.println("a"+1); // prints a1, because it concatenates the string "a" with the integer 1
    
    System.out.println((char)('a'+1)); // prints b, because 'a' is 97 in ASCII and 1 is added to it, then casted to char

    System.out.println("tanmoy"+new ArrayList<>()); // prints tanmoy[], because it concatenates the string with the string representation of the ArrayList
    System.out.println(new ArrayList<>()+"tanmoy"); // prints []tanmoy, because it concatenates the string representation of the ArrayList with the string "tanmoy"
    System.out.println(new ArrayList<>()+""+new ArrayList<>()); //to add two compllex objects we need to use at least one string

   } 
}
