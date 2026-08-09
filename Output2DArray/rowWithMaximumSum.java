package Output2DArray;

public class rowWithMaximumSum {
  public static void main(String[] args) {
      int[][] arr = {{1,3,0,5,6},{3,9,7, 9,5},{2,4,7,8,9}};
     // int sum=0;
      int max=0;
      int row=-1;
      for( int i=0; i<arr.length; i++){
        int sum=0;
        for(int j=0; j<arr[0].length; j++){
          sum+=arr[i][j];
        }
        System.out.println("Sum = "+sum);
        if(sum>=max){
        max=sum;
        row=i;
      }
    }
      System.out.println("Maximum Sum row "+row+" is "+ max);
      int maximumrowElement =Integer.MIN_VALUE;
      for(int i= row; i<=row; i++){
        for(int j= 0; j<arr[0].length; j++)
          if(arr[row][j]>= maximumrowElement)
        maximumrowElement=arr[row][j];
    }
    System.out.println("Maximum elememt of row "+row+" is "+maximumrowElement);
  }  
}
