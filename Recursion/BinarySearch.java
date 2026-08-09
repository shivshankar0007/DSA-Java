package Recursion;

public class BinarySearch {
  public static void main(String[] args) {
     int[] nums={-1,3,5,7,9,12,16,19,35}; 
    int high = nums.length;
      System.out.println(search(nums,34,0,high));
  }  
  public static int search(int[] nums, int target, int low, int high){
   if(low>=high) return -1;
    int mid = low+(high-low)/2;
    if(nums[mid]>target) return search(nums,target,low,mid-1);
    else if (nums[mid]==target) return mid;
    else return search(nums,target,mid+1,high);
  }
}
