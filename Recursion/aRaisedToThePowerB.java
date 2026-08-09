package Recursion;

import java.util.Scanner;

public class aRaisedToThePowerB {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
     System.out.print("Enter Base: ");
      int a = sc.nextInt();
      System.out.print("Enter power: ");
        int b = sc.nextInt();
        System.out.print(a+ " raised to the power " +b +" is " +pow(a,b));
   } 
//    public static int pow(int a, int b){
//     if(b==0) return 1;
//     return a*pow(a, b-1);
//    }
public static int pow(int a, int b){
    if(b==0) return 1;
    int call = pow(a,b/2);
    return ( b % 2 == 0 )? (call* call):(call*call*a);
   }
}
