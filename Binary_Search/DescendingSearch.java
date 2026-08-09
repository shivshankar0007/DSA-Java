package Binary_Search;

public class DescendingSearch {
  public static void main(String[] args) {
      int[] ram ={5789,4732,3167,647,543, 403, 232,-6,-232};
      int n=ram.length, low=0, high=n-1; 
      int target = 647, index=-1;
       while(low<=high){
        int mid = (low+high)/2;
        if(ram[mid]>target) low=mid+1;
        else if (ram[mid]<target) high=mid-1;
        else{
        index= mid;
        break;
        }
       }
       System.out.println(index);
       System.out.println(" ");
  }  
}
