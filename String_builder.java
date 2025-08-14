public class String_builder {
    public static void main(String[] args) {
        // StringBuilder is a class in Java that is used to create mutable strings.
             // StringBuilder is a mutable sequence of characters, which means it can be modified after creation.
       // It is used to create strings that can be modified, unlike String which is immutable.
         // StringBuilder is more efficient for string manipulation operations like append, insert, delete, etc.
        StringBuilder sb=new StringBuilder();
        sb.append("hello");
        sb.append(" world");
        sb.append(0);
        sb.append('a');

        System.out.println(sb); // prints hello world0a
        System.out.println(sb.length()); // prints 12, the length of the StringBuilder
        System.out.println(sb.charAt(0)); // prints h, the character at index 0
        System.out.println(sb.indexOf("lo")); // prints 3, the index of the substring "lo"

        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            sb2.append((char)(i + 'a')); // appending characters from 'a' to 'z'
        }
        System.out.println(sb2); // prints the alphabet from a to z
        System.out.println(sb2.reverse()); // prints the alphabet in reverse order from z to a
    }
}