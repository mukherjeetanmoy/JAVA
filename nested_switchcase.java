
import java.util.Scanner;

public class nested_switchcase {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the employee number :");
        int emp=input.nextInt();
        switch (emp) {
            case 1 -> System.out.println("tanmoy mukherjee ");
            case 2 -> System.out.println("souvik das");
            case 3 -> System.out.println("rocky roy ");
            case 4 -> {
                System.out.println("now enter the dept");
                String dept= input.next();
                switch (dept) {
                    case "IT" -> System.out.println("this is it dept");
                    case "ECE" -> System.out.println("this is ece dept ");
                    case "CSE" -> System.out.println("THIS IS cse dept ");
                    default -> {
                    }
                }
            }

            default -> {
            }
        }

    }
}
