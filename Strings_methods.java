
import java.util.Arrays;

public class Strings_methods {
    public static void main(String[] args) {
        String name= "Tanmoy Mukherjee";
        String name1= "i am tanmoy mukherjee";
        
        System.out.println(name.toUpperCase()); // prints TANMOY, converts the string to uppercase
        String[] arr=name1.split(" ");// splits the string into an array of substrings based on spaces
        System.out.println(Arrays.toString(arr)); // prints [i, am, tanmoy, mukherjee], the array of substrings

        String[] str=name1.split( " ",03); // splits the string into an array of 3 substrings from the start
        // the last element will contain the remaining part of the string, including any trailing empty strings
        System.out.println(Arrays.toString(str)); // prints [i, am, tanmoy mukherjee], the array of substrings with trailing empty strings removed

        String name3 = "        Tanmoy Mukherjee      ";
        System.out.println(name3.trim()); // prints Tanmoy Mukherjee, removes leading and trailing spaces
        System.out.println(name3.strip());// prints Tanmoy Mukherjee, removes leading and trailing spaces (only Java 11+)
        //both trim() and strip() methods remove leading and trailing whitespace, but strip() is more comprehensive in handling Unicode whitespace characters.
    }
}
