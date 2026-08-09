package Binary_Search;

public class FirstOccurance {
public static void main(String[] args) {
    int[] shiv = {1,1,2,2,2,3,4,5,5,5,6,7,8,11};
    int n = shiv.length, low = 0, high = n-1; int target=2, index1=-1, index2=-1;
    
    while(low<=high){
        int mid = (low+high)/2;
        if(shiv[mid]<target) low = mid+1;
        else if(shiv[mid]>target) high=mid-1;
        else {
        index1=mid;
        high = mid-1;
        }  
    }
    System.out.print("First Occarance is index "+index1+" ");
}
}
