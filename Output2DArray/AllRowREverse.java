package Output2DArray;

public class AllRowREverse {
   public static void main(String[] args) {
       int[][] arr = {{1,3,0,5,6},{3,9,7, 9,5},{2,4,7,8,9}};
       for(int i=0; i<arr.length; i++){
        for(int j=arr[0].length-1; j>=0; j--){
          System.out.print(arr[i][j]+" ");
        }
        System.out.println(" ");
       }
   } 
}
