public class ex4 {
    public static void main(String[] args)
    {
        int n=1234;
        int r=0;
        while(n>0){
            int d=n%10;
            r=r*10+d;
            n=n/10;
        }
        System.out.println("result "+r);
    }
}
