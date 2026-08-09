package Arrays;

import java.sql.Array;
import java.util.Scanner;
public class ArrauBasics {
    // public static void main(String[] args) {
    //   int[] x = {6,19,5,7,9,-7,-5,87,16,45};
    //     System.out.println(x[2]);
    //     x[3]=11;
    //     System.out.println(x[3]);
        // int[] arr = new int[7];
        // arr[0]=10;
        // arr[1]=5;
        // arr[3]=7;
        // arr[2]=8;
        // arr[4]=6;
        // System.out.println(x.length);
    //    for(int i=0;i<x.length; i++){
    //     System.out.print(x[i]+" ");
    //    } 
    
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter Array size: ");
//       int n = sc.nextInt();
//      int[] arr = new int[n];
//      System.out.print("Enter Array Element: ");
//      for(int i=0; i<n; i++){
//         arr[i]=sc.nextInt();
//          System.out.print( arr[i]+" ");
//      }
//      System.out.println(" ");
//     //  for(int i=0; i<n; i++ ){
//     //    if(arr[i]<0) 
//     //     System.out.print( arr[i]+" ");
//     //  }
//     int mul =1;
//     int sum = 0;
//     int max = arr[0];
//     int min = arr[0];
//     int i;
//  for( i=0; i<n; i++){
//     mul*= arr[i];
//     sum+=arr[i];
//     {if(arr[i]>max)
//      max=arr[i];}

//     { if(min>arr[i])
//      min= arr[i];}


   
//  }
//  System.out.println("Multiflication of All Array elements: " +mul);
//  System.out.println("Sum of All Array elements: " +sum);
//  System.out.println("Maximum of All Array elements: " +max);
//  System.out.println("Minimum of All Array elements: " +min);
//     }
public static void main(String[] args) {
    // Given an Array, print negative elements only
    
    int[] x = {2,-6,4,-4,-5,7,8,-9};
    for(int i=0; i<x.length; i++){
        if(x[i]<0){
            System.err.print(x[i]+" ");
            System.err.println("Index"+" "+ i);
        }
    }
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter The size of Array: ");
    // int n = sc.nextInt();
    // System.out.println("Enter the Elements of Array: ");
    //  int [] arr =new int[n];
    //  for(int i = 0; i<n; i++){
    //  arr[i] = sc.nextInt();
    //  }
    // for(int i = 0; i<n; i++){
    //    if(arr[i]<0) 
    //    System.out.print("Negative Elements given Array: "+arr[i]+" ");
    // }
       
   // Print sum of elements of the Array.
// Scanner sc= new Scanner(System.in);
// System.out.print("Enter the size of Array: ");
// int n = sc.nextInt();
// System.out.print("Enter the Array Elements: ");
// int [] arr = new int[n];
// for (int i = 0; i < n; i++) {
//     arr[i] = sc.nextInt();
// }
// int sum = 0;
// for (int i = 0; i < n; i++){
//  sum+=arr[i];
// }
// System.out.println("Sum of Elements of the array: " +sum+" ");

// Print the MAximum element in the array
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter the Size of Array: ");
// int n = sc.nextInt();
// System.out.println("Enter Element of Array: ");
// int[] Shivsagar = new int[n];
// for(int i=0; i<n; i++){
//     Shivsagar[i]= sc.nextInt();
// }
// int max = Integer.MIN_VALUE;
// for(int i=0; i<n; i++){
//     if(Shivsagar[i]> max){
//       max=Shivsagar[i];
//     }
// }
//  System.out.println("Maximum element of Array: " + max+" ");


    }
}

