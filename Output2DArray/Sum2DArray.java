package Output2DArray;

public class Sum2DArray {
public static void main(String[] args) {
    int[][] arr = {{1,3,0,5,6},{3,5,7, 9,5},{2,4,7,8,9}};
    int sum = 0;
    for(int i=0; i<arr.length; i++){
        for(int j=0; j<arr[0].length; j++){
           System.out.print(arr[i][j]+" ");
            sum+= arr[i][j];
        }
        System.out.println(" ");
    }
    System.out.println("Sum = "+sum);
}
}
