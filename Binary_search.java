public class Binary_search {
 public static void main(String[] args) {
    int[] arr = {1,25,31,44,52,66,74,86};
    int indices =search(arr,25);
    System.out.println("the element is at :"+indices);
    
    
 }
  static int search(int[] arr, int target){
    int index=-1;
    int start=0;
    int end=arr.length-1;
    while (start<=end) {
        int mid=(start+end)/2;
        if (arr[mid]==target) {
            index=mid;
            break;
        }else if(arr[mid]>target){
            end=mid-1;
        }
        else{
            start=mid+1;
        }
    }


    return index;
  }

}
