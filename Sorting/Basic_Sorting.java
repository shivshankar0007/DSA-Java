package Sorting;
import java.util.Scanner;
public class Basic_Sorting {
    // Check the Array is sorted
  public static void main(String[] args) {
      Scanner sc= new Scanner(System.in);
     System.out.print("Enter the size of Array: ");
      int n= sc.nextInt();
      int[] arr = new int[n];
      System.out.print("Enter the Array Element: ");
      for( int i=0; i<n; i++){
        arr[i]= sc.nextInt();
      }
      boolean flag = false;
      for(int i=0; i<arr.length-1;i++){
        if(arr[i]>arr[i+1]){
        flag=true;
        break;
        
      }
    }
 {if(flag==true){
        System.out.print("Array is not Sorted: ");
//         else
//         System.out.println("Array is Sorted");
// int[] arr = { 5,-2,6,7,2,0,7,2};
// int n=arr.length;
     print(arr);
     System.out.print("Sorted Array:");
      for(int i=0; i<n-1; i++){
       for(int j=0; j<n-1-i; j++){
        if(arr[j]>arr[j+1]){
          int temp = arr[j];
          arr[j]=arr[j+1];
          arr[j+1]= temp;
        }
        
        }
    }
    for(int j=0; j<n; j++){
     System.out.print( arr[j]+" ");
    }
  }
  else
  System.out.println("Array is sorted:");
      } 
    }
      public static void print(int[] arr){
      for(int ele: arr){
        System.out.print(ele + " ");
      }
      System.out.println(" ");
      }
  }  

