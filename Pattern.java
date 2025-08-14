public class Pattern {
    public static void main(String[] args) {
        /*
         ******
         ******
         ******
         ******
         ******
         */
        for (int  i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }

        /*
         * 
         **
         ***
         ****
         ***** 
         */
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j <=i; j++) {
                 System.out.print("*");
            }
            System.out.println(" ");
        }
        /*
         *****
         ****
         ***
         **
         *
         */
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5-i; j++) {
                 System.out.print("*");
            }
             System.out.println("");
        }
        /*
         * 1
         * 12
         * 123
         * 1234
         * 12345
         */
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println("");
        }
        /*
         * 
         **
         ***
         ****
         ***** 
         ****
         ***
         **
         *
         */
        int n=5;
        for (int i = 0; i < 2*n; i++) {
         int total_in_row=i>n? 2*n-i:i;
            for (int j = 0; j <  total_in_row; j++) {
                System.out.print("*");
            } 
            System.out.println("");
            
        }
        /*
             *
            **
           ***
          ****
         *****
         */
        n=5;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < n-i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
        /*
           *
          ** 
         */
    }
}
