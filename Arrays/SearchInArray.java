package Arrays;
import java.util.Scanner;
public class SearchInArray {
   public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     System.out.print("enter the size of Array: ");
     int n= sc.nextInt();
     System.out.print("Enter the Elements of Arrays: ");
     int[] Array = new int[n];
     for(int i=0; i<n; i++){
        Array[i]=sc.nextInt();
     }
     System.out.print("Enter the Searching Element: ");
     int Target = sc.nextInt();
     boolean flag = false;
     for (int i = 0; i < n; i++) {
        if(Array[i]==Target) {
          flag= true; 
          break;
        }
     }
     if(flag==true)
        System.out.println("Element is Present");
        else
           System.out.println("Element is not Present");
   } 
}
