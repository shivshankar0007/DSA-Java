package Binary_Search;

public class MaximumCount {
 public static void main(String[] args) {
    int[] jaya = {-2,-1,1,2,4};
    int n =jaya.length, low = 0, high = n-1;
    int negative=0; int positive=0;
    while(low<=high){
        int mid = (low+high)/2;
       if(jaya[mid]>0 && jaya[mid-1]<0){
            negative= mid;
            positive=n-mid;
            break;
        }
        else if(jaya[mid]<0 && jaya[mid+1]>0){
            negative= mid+1;
            positive=n-mid-1;
            break;
        }
        else if(jaya[mid]>0)
            high=mid-1;
            else
            low = mid-1;
    } 
    System.out.println("No. of Negative number: "+negative);
    System.out.println("No. of Positive number: "+positive);
 
}   
}
