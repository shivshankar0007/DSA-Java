package loops_java;
import java.util.Scanner;
public class Whileloop {
    public static void main(String[] args) {
      
    // Count digit of a number.@interface
//     Scanner sc= new Scanner(System.in);
//     System.out.print("Enter Digit: ");
//     int n = sc.nextInt();
//     if(n==0)n=7;
//    int count= 0;
//    while(n!=0){
//     n/=10;
//     count++;
//    }
//    System.out.println(count);

//Print sum of digit of a number.@interface
// Scanner sc= new Scanner(System.in);
// System.out.print("Enter a Digit: ");
// int n = sc.nextInt();
// int sum=0; int i;
// while(n!=0){
//   i= n%10;
//     sum+=i;
//     n/=10;
// }
// System.out.println((sum>0)? sum:-sum);

// Length
// int x = Integer.MAX_VALUE;
// System.out.println(x);
// int y = Integer.MIN_VALUE;
// System.out.println(y);
// Long z = Long.MAX_VALUE;
// System.out.println(z);
// Long Z = Long.MIN_VALUE;
// System.out.println(Z);

// Reverse of a number.@interface
//  Scanner sc = new Scanner(System.in);
//  System.out.print("Enter a Number: ");
//  int n= sc.nextInt();
//  int Rev=0; int i;
//  while(n!=0){
//     Rev*=10;
//     i=n%10;
//     Rev=Rev+i;
//     n/=10;
   
//  }
//  System.out.print(Rev);

// Print sum of number & its Reverse
// Scanner sc =new Scanner(System.in);
// System.out.print("Enter a number: ");
// int n= sc.nextInt();
// int sum=0; int Rev=0; int i;
// while(n!=0){
//     Rev*=10;
//     i=n%10;
//     Rev+=i;
//     sum+=i;
//     n/=10;
// }
// System.out.println("Reverse of given number is " +Rev);
// System.out.println("Sum of Given number digits is "+sum);

// Factorial of a number. 
// Scanner sc=new Scanner(System.in);
// System.out.print("Enter a Number: ");
// int n=sc.nextInt();
// int fact=1; int a=n;
// while(n!=0){   
// fact*=n;
// n--;
// }
// System.out.println("Factorial of"+" "+a+" " +"is"+" "+fact);
// int fact=1;
// for(int i=1; i<=n; i++){
//     fact*=i;
// }
// System.out.println(fact);

// 'a' raise to the power 'b'.
Scanner sc = new Scanner(System.in);
System.out.print("Enter First Number: ");
int a=sc.nextInt();
System.out.print("Enter Second Number: ");
int b=sc.nextInt();
int n=a; 
a=1;
while(b!=0){
 a*=n;
 b--;
}
System.out.println(a);
} 
}
