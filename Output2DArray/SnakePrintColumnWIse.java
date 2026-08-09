package Output2DArray;

public class SnakePrintColumnWIse {
  public static void main(String[] args) {
      int[][] arr = {{1,3,0,5,6},{3,9,7, 9,5},{2,4,7,8,9}};
      for(int i=0;  i<arr.length; i--){
        
       for(int j=0; j<arr[0].length; j++){
        if( j%2==0)
        System.out.print(arr[i][j]+" ");
        else
        
        
        System.out.println("");
       }
       System.out.println(" ");
      }
  }  
}
