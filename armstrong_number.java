// finding armstrong number between 100 to 1000
public class armstrong_number {
    public static void main(String[] args) {
       
        for (int i = 100; i <= 1000; i++) {
            if (isArmstrong(i)!=0){
            System.out.println(i);}
        }
       
    }
    static int isArmstrong(int n){
       int sum=0;
        int armstrong = 0;
       int a=n;
        while (a>0) {
            int k= a%10;
            sum=sum+(k*k*k);
            a=a/10;
        }
        if (sum==n) {
          armstrong=n;
        }
        return armstrong;
        
    }
}
