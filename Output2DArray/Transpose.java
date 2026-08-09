package Output2DArray;

public class Transpose {
  public static void main(String[] args) {
      int[][] arr = {{1,4,0,5,6},{3,9,7, 9,5},{2,4,7,8,9},{8,5,3,8,1},{9,3,5,7,5}};
     print(arr);
      for(int i=0; i<arr.length; i++){
        for(int j=0; j<i; j++){
          int temp = arr[i][j];
          arr[i][j] =arr[j][i];
          arr[j][i]= temp;  
        }
      }
      System.out.println(" ");
    print(arr);
    for(int i=0; i<arr.length; i++){
        int startcl=0,endcl=arr[0].length-1;
        while(startcl<endcl){
       int temp=arr[i][startcl];
          arr[i][startcl]=arr[i][endcl];
          arr[i][endcl]= temp;
            startcl++;
            endcl--;
        }
    }
    System.out.println(" ");
    print(arr);
}
  private static void print(int[][] arr){
    for(int[] a:arr){
        for(int ele:a){
            System.out.print(ele+" ");
        }
        System.out.println(" ");
    }
  } 
}
