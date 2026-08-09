package Recursion;

public class FunctionCallingItself {
   public static void main(String[] args) {
      print(0);
   } 
   public static void print(int n){
    if(n==10) return;
System.out.println("Radhika");
     print(n+1);
   }
}
