
import java.util.Arrays;

public class Search_in_strings {
    public static void main(String[] args) {
        String name="tanmoy";
        System.out.println(Arrays.toString(name.toCharArray()));
        System.out.println(searchElement(name, 'x'));
        System.out.println(search(name, 'y'));
    }
    static boolean searchElement(String str, char target){
        boolean present =false;
        for (int i = 0; i < str.length(); i++) {
            if(target==str.charAt(i)){
                present=true;
            }
        }
        return present;
    }
    static boolean search(String str, char target){
        for (char ch : str.toCharArray()) {
            if (target==ch) {
                return true;
                
            }
        }
        return false;
    }
}
