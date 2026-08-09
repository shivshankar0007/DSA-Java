package Method;

import java.util.Scanner;


public class Syntax {
  //   public static int shivsagar(int n){
  //     System.out.println("Mahakaal"); 
  //     if(n>=0) return 5; 
  //     else return 10;
  //   }
  // public static void main(String[] args) {
  //   System.out.println("harsh");
  //   System.out.println(shivsagar(4)+6); 
  //   System.out.println("Ram"); 
  //   // yashika yashika khushi ajay yashika khushi
  //   // archit lakshay malini archit lakshay malini......
  // }  
//public static void main(String[] args) {
//   Scanner sc = new Scanner(System.in);
//   int n = sc.nextInt();
//   int r = sc.nextInt()
// ; int nfact = 1;
//  for( int i=1; i<=n; i++){
//   nfact*=i;
//   int rfact = 1;} 
//  int rfact = 1;
//   for(int i =1; i<=r; i++){
//     rfact*=i;
//   }
// int nrfact=1;
// for(int i=1; i<=n-r; i++){
//   nrfact*=i;
// }
// int ncr; int npr;
// ncr = nfact/(rfact*nrfact);
// npr = nfact/nrfact;
// System.out.print(ncr+" ");
// System.out.println(npr+" ");
 //}
// public static int  Shivsagar(int x){
//   int f= 1;
//   for(int i=1; i<=x;i++){
//     f*=i;
//   }
//   return f;
// }
// public static void main(String[] args) {
//   Scanner sc = new Scanner (System.in);
//   System.out.print("Enter the number of n : ");
//   int n = sc.nextInt();
//   System.out.print("Enter the number of r : ");
//   int r = sc.nextInt();
//   int ncr = Shivsagar(n)/(Shivsagar(r)*Shivsagar(n-r));
//   int npr = Shivsagar(n)/Shivsagar(n-r);
//   System.out.println("Enter the ncr: "+ ncr);
//   System.out.print("Enter the npr: "+npr+" ");
// }
public static void swap(int a, int b){
  int temp = a;
  a = b;
  b = temp;
  System.out.println(a +" " +b+ " ");
}
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the First Element: ");
    int a = sc.nextInt();
    System.out.print("Enter the Second Element: ");
    int b = sc.nextInt();
    System.out.println(a +" " +b+ " ");
swap(a,b);

}
}

