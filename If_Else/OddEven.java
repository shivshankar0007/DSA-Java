package If_Else;
 import java.util.Scanner;
public class OddEven {
  public static void main(String[] args) {
   Scanner Ansh = new Scanner (System.in);
   // Take positive integer input and tell if it is odd or even
   System.out.print("Enter The number: ");
   int n = Ansh.nextInt();
   if(n%2==0)
   {
    System.out.println("Even number ");
   }
   else
   {
   System.out.println("Odd number ");
   }
   // Take positive integer input and tell if it is divisible by 5 or not.
   System.out.print("Enter The number: ");
int x = Ansh.nextInt();
if(x%5==0)
{
    System.out.println("Divisible by 5");
}
else
{
System.out.println("Not Divisible by 5");
}

  }  
}   

