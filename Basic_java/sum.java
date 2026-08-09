//  package Basic_java;
import java.util.Scanner;
public class sum {
    public static void main(String[] args) {
   Scanner Shivsagar = new Scanner(System.in);
//  System.out.print("Enter the First value: ");
//  int x = Shivsagar.nextInt();
// System.out.print("Enter the Second Value: ");
//  int Y = Shivsagar.nextInt();
//    System.out.print("Sum: ");
//    Object sum;
//    sum = x+Y;
//    System.out.print(sum);
System.out.print("Enter the Amount:"); 
double p = Shivsagar.nextDouble();
System.out.print("Enter the Rate:"); 
double r = Shivsagar.nextDouble();
System.out.print("Enter the Time:"); 
double t = Shivsagar.nextDouble();
// Object Simple_Intrest;
 double Simple_Intrest = p*r*t/100;
System.out.print("Simple Intrest:");
System.out.println(Simple_Intrest);
double Tamount = p + Simple_Intrest;
System.out.print("Total Amount:");
System.out.println(Tamount);
    }

}