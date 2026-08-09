package Recursion;

public class nthFibonacci {
//    public static void main(String[] args) {
//        System.out.println(fibonacci(20));
//    } 
//    public static int fibonacci(int n){
//     if(n==0 || n==1) return n;
//     return fibonacci(n-1)+fibonacci(n-2);
//    }

public static void main(String[] args) {
    int[] arr={5,3,7,14,76,9,34,5};
  int ele = 9;
  System.out.println(exists(arr,ele,0));
}
public static boolean exists(int[] arr, int ele, int idx){
    
    if(idx>=arr.length) return false;
    if(arr[idx]== ele) return true;
    return exists(arr,ele,idx+1);
}
}
