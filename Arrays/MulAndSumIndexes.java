package Arrays;
import java.util.Scanner;

public class MulAndSumIndexes {
   public static void main(String[] args) {
       //Multiply odd indexed elements by 2 and add 10 to even indexed elements
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter the size of Arrays: ");
      int n= sc.nextInt();
      System.out.print("Enter elements of Array: ");
      int[] Ra = new int[n];
      for(int i= 0; i<n; i++){
        Ra[i] = sc.nextInt();
      }
       for(int i= 0; i<n; i++){
        if(i%2==0)
        System.out.println(10+Ra[i]+" ");
        else
        System.out.println(2*Ra[i]+" ");
       }
   } 
}
