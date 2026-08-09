package Output2DArray;
import java.util.Scanner;
public class maximumElement {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of Row : ");
          int k = sc.nextInt();
          System.out.print("Enter the number of Colomn : ");
          int l = sc.nextInt();
        int[][] arr = new int[k][l];
        for(int i=0; i<k; i++){
for(int j = 0; j<l; j++){
     arr[i][j] = sc.nextInt();
}
        }
        System.out.println(" ");
        int max= arr[0][0];
        for(int i=0; i<k; i++){
    for(int j=0; j<l; j++){
        if(arr[i][j]> max)
        max= arr[i][j];
    }
}
System.out.println("Maximum Element in given 2D array: " +max);  
} 
}
