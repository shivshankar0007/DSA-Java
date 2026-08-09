//Take integer input and print the absolute of that integer.
package If_Else;
import java.util.Scanner;
public class Absolutevalue {
    public static void main(String[] args) 
        {
            // Scanner sc = new Scanner(System.in);
            // System.out.print("Enter the Number: ");
            // int n = sc.nextInt();
            // if(n>=0)
            // {
            //     System.out.println(n);
            // }
            //     else{
            //  System.out.println(-n);
                // }
            //    if(n<=0) n=-n;
            //    System.out.println(n);

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the number:");
            double n = sc.nextDouble();
int x = (int)n;
if(n-x>0)
System.err.println("Not an Integer");
else
System.out.println(" is an Integer");
                }
}
