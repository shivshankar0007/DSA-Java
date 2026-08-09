package loops_java;
import java.util.Scanner;
public class BreakContinue {
   public static void main(String[] args) {
    //WAP to check if a given number is prime or not.@interface
    //or
    //WAP to check if a given number is composite or Prime.@interface
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the value:");
    int n = sc.nextInt();
    int x=0;
    for(int i=2; i<=n-1;i++){
    if(n%i==0){
     x=1;
    break;
    }
    }
    if(x==1) 
    System.out.println("Composite number");
    else
    System.out.println("prime number");

    boolean flag = true;
    for(int i=2; i<n; i++){
        if(n%i==0){
            flag=false;
         break;
        }
    }
    if(n==1) System.out.println("not prime nor composite");
    else if(flag==true){ System.out.println("Prime Number");
    System.out.println("Not a composite Number");
}
    else {
        System.out.println("not a Prime Number");  
        System.out.println("Composite Number");
} 

//  boolean flag = true;
//     for(int i=2; i<=Math.sqrt(n); i++){
//         if(n%i==0){
//             flag=false;
//          break;
//         }
//     }
//     if(n==1) System.out.println("not prime nor composite");
//     else if(flag==true){ System.out.println("Prime Number");
//     System.out.println("Not a composite Number");
// }
//     else {
//         System.out.println("not a Prime Number");  
//         System.out.println("Composite Number");
// } 

//Print all even numbers from 1 to 100.@interface
// Scanner even = new Scanner(System.in);
// System.out.println("Enter a Number");
// int n = even.nextInt();

// for(int i=1; i<=Math.sqrt(100); i++){
// if(i%2==0){
// System.out.println(i);
// System.out.println(100/i);
// }
// }

// for( int i=1; i<=100; i++){
//     if(i%2==1) continue;
//     System.out.print(i+"  ");
// }


}
}