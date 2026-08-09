package Arrays;
import java.util.Arrays;
import java.util.Scanner;
public class ArrayOtherDataType {
//   public static void main(String[] args) {
//     int[] arr ={4,1,7,-3,10,5};
//     print(arr);
//    System.out.println(""); 
//     Arrays.sort(arr);
//     print(arr);
//   }
//    public static void print(int[] arr){
// for(int i = 0; i < arr.length; i++){
//   System.out.print(arr[i]+" ");
// }
   
//   }  


// public static void main(String[] args) {
//     int[] arr = {2,5,-7,4,9};
//     for(int i = 0; i < arr.length; i++){
//      System.out.print((i%2!=0) ? 2*arr[i]+" ":10+arr[i]+" " ); 
//       // System.out.print(arr[i] +" ");
//     }

//}

// public static void main(String[] args) {
//     int a = 4;
//     int [] arr ={10,20,30,40};
//     int [] brr = new int[arr.length];
//     for(int i =0; i< arr.length; i++){
//       brr[i]=arr[i];
//     }
//     for(int i=0; i<arr.length; i++){
//     System.out.print(brr[i] +" ");
// }
// }
// Searching a number in array.
// public static void main(String[] args) {
//   int[] arr = {5,7,27,18,45,9,6};
//   int target = 45;
//   boolean flag = false;

//   for(int i = 0; i<arr.length; i++){
// if(arr[i]==target){
// flag = true;
// break;
//   }
// }
//   if(flag==true)
//   System.out.println("Element Exist in Arrays");
//   else
//   System.out.println("Element not exist in Array");
// }
// public static void main(String[] args) {
// //   // int sum = 0;
// int[] arr = {5,7,27,18,45,9,-6};
//   int Target = 12;
//   // int i=0; int j=0;
//   boolean flag = false;
  
// for( int i=0; i>arr.length; i++)
// {
// for(int j=i+1; j>arr.length; j++){
//   if(arr[i]+arr[j]==Target){
// flag = true;
// break;
//   }

// System.out.println((flag==true)? "found the target"+ Target +" ": "target not found");
// }
// }
// }

//Print the second Maximum element in the array
// public static void main(String[] args) {
//     int[] arr = {4,5,16,6,3,2,5,6};
//     int max = Integer.MIN_VALUE;
//     for(int i=0; i<arr.length; i++){
//       if(arr[i]>max) max=arr[i];
//     }
   
//     System.out.println("First maximum element in Array: " +max);
//      int semax = Integer.MIN_VALUE;
//     for(int i=0; i<arr.length; i++){
//       if((arr[i]>semax) && (arr[i]!=max) )semax=arr[i];
//     }
//   System.out.println("Second maximum element in Array: " +semax);
// }
public static void Reverse(int[] arr, int n ){
 for(int i= n-1; i>=0; i--){
  System.out.print(arr[i]+" ");
}
}
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
   System.out.print("Enter Thr size of Array: ");
    int n= sc.nextInt();
int[] arr= new int[n];
System.out.print("Enter the ELement of Array: ");
    for (int i = 0; i < n; i++) {
      arr[i] = sc.nextInt();
    }
      System.out.print("Arrays Elements: ");
      for(int i = 0; i < n; i++){
        System.out.print(arr[i]+" ");
      } System.out.println("Reverse Arrays: ");
       Reverse(arr, n);
      


}
 


}