package Binary_Search;

public class FloorArray {
  public static void main(String[] args) {
      int[] arr = {1,2,8,10,10,12,19};
      int n = arr.length-1, low =0, high = n;
      int target = 17, index = -1;
      while(low<=high){
        int mid = (low+high)/2;
        if(arr[mid]>=target){
        high = mid - 1;
        } 
        else {
            index=mid;
        low = mid+1;
      }
    }
      System.out.print(index);
      System.out.println(" "+ arr[index]);
      System.out.println(" ");
  }  
}
