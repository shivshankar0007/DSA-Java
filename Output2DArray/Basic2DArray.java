package Output2DArray;
import java.util.Scanner;
public class Basic2DArray {
 public static void main(String[] args) {
//     int[][] arr = new int[3][4]; 
//     for(int i=0; i<3; i++){
//         for(int j=0; j<4; j++){
// System.out.print(arr[i][j]+" ");
//         }
//         System.out.println(" ");
//     }  
// System.out.println(arr.length+"*"+arr[0].length);
  
Scanner sc = new Scanner(System.in);
System.out.print("Enter the number of row: ");
int k = sc.nextInt();
System.out.print("Enter the number of colomn: ");
int L = sc.nextInt();
   int[][] arr = new int[k][L];
    for(int i=0; i<k; i++){
        for(int j=0; j<L; j++){
            arr[i][j]=sc.nextInt();
        }
    }
            System.out.println(" ");
    for(int i= 0;i<arr.length; i++){
        for(int j = 0; j<arr[0].length; j++){
System.out.print(arr[i][j]+" ");
        }
   System.out.println(" ");
    }
}    
}
