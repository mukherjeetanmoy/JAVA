public class maxElementofArray {
    public static void main(String[] args) {
        int arr[]={34,11,-2,8,9,11,1111,2,3};
        System.out.println("the max element is : "+ max(arr));

    }
    static int max(int[] nums){
        int ans=Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i]>ans){
                ans=nums[i];
            }
        }
        return ans;
    }
}
