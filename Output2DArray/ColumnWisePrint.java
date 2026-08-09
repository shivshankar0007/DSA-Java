package Output2DArray;

public class ColumnWisePrint {
   public static void main(String[] args) {
       int[][] arr = {{1,3,0,5,6},{3,9,7, 9,5},{2,4,7,8,9}};
       for(int i=0; i<arr[0].length; i++){
        for(int j= 0; j<arr.length; j++){
System.out.print(arr[j][i]+" ");
        }
        System.out.println(" ");
       }
       
   } 
}
