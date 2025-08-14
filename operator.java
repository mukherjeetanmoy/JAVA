public class operator {
    public static void main(String[] args)
    {
        int a=90;
        int b=12;
        System.out.println(a+b);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(a/b);
        System.out.println(a%b);

        System.out.println(++a);//unary operator (pre increment operator)first increment then use
        System.out.println(a++);//(post increment operator) first use then increment
        System.out.println(a);  //same for decrement
        
        boolean b1=true;
        System.out.println(!b1);//it is also a unary fuction but it will not change the original value- change for that statement only;
        System.out.println(b1);

        boolean b2= a==b;//==,>,<,! - comparison operator
        System.out.println(b2);
        //we can directly compare in java only without boolean datatype
        System.out.println(a==b);
        System.out.println(a<=b);
        System.out.println(a>=b);
        System.out.println(a!=b);
        System.out.println(a>b);
        System.out.println(a<b);

        // = assign ment operator
       a+=b;//means =>a=a+b;
        System.out.println(a);
        

    }
}
