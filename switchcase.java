
import java.util.Scanner;

public class switchcase {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter a fruit name :");
        String fruit=input.next();

        switch (fruit) {
            case "Apple" -> System.out.println("good fruit to have ");
            case "mango" -> System.out.println("King of fruits");
            case "grapes" -> System.out.println("small fruit ");
            default -> System.out.println("enter a valid fruit ");
        }

        //better way to write and looks very clean also

        System.out.println("enter a day :");
        int day=input.nextInt();
        switch(day){
            case 1->System.out.println("monday");
            case 2->System.out.println("tuesday");
            case 3->System.out.println("thrusday");
            case 4->System.out.println("friday");
            case 5->System.out.println("satday");
            case 6->System.out.println("wed");
            case 7->System.out.println("sun");
            default->System.out.println("enter a valid date ");
        } //in this method break is already defined in each cases

        System.out.println("enter a day :");
        int day1=input.nextInt();
        switch (day1) {
           
            case 1, 2, 3, 4, 5 -> System.out.println("weekday");
            case 6, 7 -> System.out.println("weekend ");
                
          default -> System.out.println("enter a valid day");
        }
    }
}
