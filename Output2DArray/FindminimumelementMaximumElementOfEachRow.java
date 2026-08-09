package Output2DArray;
import java.util.List;
import java.util.ArrayList;
public class FindminimumelementMaximumElementOfEachRow {
    public static void main(String[] args) {
       int[][] arr = {{1,3,0,5,6},{3,9,7, 9,5},{2,4,7,8,9}};
       List<Integer> ark = new ArrayList<>();
       for(int i=0; i<arr.length; i++){
        int rowmax = Integer.MIN_VALUE;
        for(int j=0; j<arr[0].length; j++){
              if(rowmax<=arr[i][j])
              rowmax=arr[i][j]; 
       }
       
      ark.add(rowmax);   
    }
        System.out.println( "ArrayList "+ark);
       int allrowmin = Integer.MAX_VALUE;
        for(int i=0; i<ark.size(); i++){
            if(ark.get(i)<=allrowmin)
            allrowmin=ark.get(i);
        }
         System.out.println( "maximum element of each row minimum element is "+allrowmin);
    }
}
