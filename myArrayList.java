import java.util.*;
public class myArrayList {
    public static void main(String[] args) {
       ArrayList<Integer> list = new ArrayList<>();
       list.add(55);
    list.add(33);
    list.add(11);

    System.out.println(list);//print the list
    System.out.println(list.get(1)); //get the element at index 1
    System.out.println(list.size());//print the size of the list
    System.out.println(list.isEmpty());//check if the list is empty
    System.out.println(list.contains(31));//check if the list contains the element 31
    System.out.println(list.set(1, 99));//set the element at index 1 to 99 and print the old value
    System.out.println(list);//print the updated list
    System.out.println(list.indexOf(55)); //get the index of the element 55
    System.out.println(list.remove(0));//remove the element at index 0 and print it
    System.out.println(list);//print the list after removal

    //taking input from the user
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter 5 integers to add to the list:");
    for (int i = 0; i <5; i++) {
        list.add(sc.nextInt()); //adding elements to the list from user input
        
    }
    System.out.println(list);//print the list after user input
    }
}
