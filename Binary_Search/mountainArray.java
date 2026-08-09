package Binary_Search;

public class mountainArray {
 public static void main(String[] args) {
    int[] mount = {1,9,6,3,-1};
     int n = mount.length, low = 1, high = n-2, index = -1;
   
   while(low<=high){
    int mid = (low+high)/2;
    if(mount[mid]>mount[mid-1] && mount[mid]>mount[mid+1]){
        index = mid;
    break;
    }
    else if(mount[mid]>mount[mid-1] && mount[mid]<mount[mid+1]){
        low = mid + 1;
    }
    else
    high = mid;
    }
    System.out.print("The mountain Element is "+ mount[index] +" at index "+ index);
    System.out.println("");
   }
 }   

