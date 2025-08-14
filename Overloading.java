public class Overloading {
    public static void main(String[] args) {
        int ans=fun(4,6);
        int ans1=fun(4,6);
        int ans2=fun(4,6,7,8,9);
        int ans3=fun(4,6,7,8,9,10);
        System.out.println(ans2 );
        System.out.println(ans3 );
        System.out.println(ans );
        System.out.println(ans1 );

    }
    static int fun(int a, int b) {
        return a + b;
    }
    static int fun(int...v) //...v is used to accept variable number of arguments
    {
        int multiply=1;
        for(int i=0;i<v.length;i++){
            multiply=multiply*v[i];
        }
        return multiply;
    }
}
