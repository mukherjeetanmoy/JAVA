public class Strings {
    public static void main(String[] args) {
        String a= " Tanmoy";
        String b=" Tanmoy";
        // here string a and b are pointing to the same object in the string pool
        //to change the value of the object we need to create a new object
        System.out.println(a==b); // true, because they point to the same object in the string pool
        System.out.println(a.equals(b)); // true, because they have the same content

        String c= new String("Tanmoy");
        // here string c is a new object in the heap memory but not in string pool
        System.out.println(a==c); // false, because they point to different objects
        System.out.println(a.equals(c)); // true, because they have the same content

        String d= new String ("Tanmoy");
        System.out.println(c==d); // false, because they point to different objects
        System.out.println(c.equals(d)); // true, because they have the same content

    }
}
