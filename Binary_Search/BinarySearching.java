package Binary_Search;

public class BinarySearching {
    public static void main(String[] args) {
        int[] arr = {-76,-4,9,28,47,49,510,615,9911,99999};
        int low = 0,n=arr.length ,high = n-1; int target=5110, index=-1;
        while(low<=high){
          int  mid = (low+high)/2;
          if(arr[mid]>target) high = mid-1;
          else if(arr[mid]<target) low =mid+1;
           else {
           index=mid;
           break;}
        }
        System.out.print("find the target at index"+" "+index);
        System.out.println(" ");
    }
}
