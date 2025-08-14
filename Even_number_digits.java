public class Even_number_digits {
    public static void main(String[] args) {
        int[] arr={34,2222,34,56,701,55};
        System.out.println(even_digits(arr));
        
    }
    static int even_digits(int[] num){
        int count1=0;
        
        for (int i = 0; i < num.length; i++) {
            int count=0;
            while (num[i]>0) {
                
            int temp=num[i]%10;
            count++;
            num[i]=num[i]/10;
            
            }
            if(count%2==0){
                count1++;
            }
        }
        return count1;
    }
}
