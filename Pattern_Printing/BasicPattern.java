package Pattern_Printing;
import java.util.Scanner;
public class BasicPattern {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    // System.out.print("Enter the number of rows: ");
    // int row = sc.nextInt();
    // System.out.print("Enter the number of colomn: ");
    // int col = sc.nextInt();
    System.out.print("Enter the number: ");
    int n = sc.nextInt();
    //Print the given Pattern  
    // * * * * 
    // * * * * 
    // * * * * 
    // * * * * 
    // for(int i=1; i<=4; i++){
    //     for(int j=1; j<=4; j++){
    //         System.out.print("* ");
    //     }
    //     System.out.println();
    // }

    // Print the Given pattern. condition Number Square
    //  1 2 3 4  
    //  1 2 3 4  
    //  1 2 3 4  
    //  1 2 3 4  
    // for(int i=1; i<=n; i++){
    //   for(int j = 1; j <= n; j++){
    //     System.out.print(j+" ");
    //   }
    //   System.out.println(" ");
    // }
   // Print the given pattern Alphabet Square
// A B C D  
// A B C D  
// A B C D  
// A B C D  
  //  for(int i = 1; i<=n; i++){
  //   for(int j=1; j<=n; j++){
  //     System.out.print((char)(j+64)+" ");
  //   }
  //   System.out.println(" ");
  //  }

//Print the given pattern Alphabet Square
// a b c d  
// a b c d  
// a b c d  
// a b c d 
//  for(int i = 1; i<=n; i++){
//     for(int j=1; j<=n; j++){
//       System.out.print((char)(j+96)+" ");
//     }
//     System.out.println(" ");
//   }

// Print the given pattern Number Square
// 1 1 1 1  
// 2 2 2 2  
// 3 3 3 3  
// 4 4 4 4  
// for(int i=1; i<=n; i++){
//   for(int j=1; j<=n; j++){
//     System.out.print(i+" ");
//   }
//   System.out.println(" ");
// }

// Print the given pattern Star Rectangle
// * * * * *  
// * * * * *  
// * * * * *  
//  for(int i=1; i<=row; i++){
//   for(int j=1; j<=col; j++){
//     System.out.print("*"+" ");
//   }
//   System.out.println(" ");
//   }  

//Print the given pattern Alphabet Square
// A A A A  
// B B B B  
// C C C C  
// D D D D 
// for(int i = 1; i<=n; i++){
//     for(int j=1; j<=n; j++){
//       System.out.print((char)(i+64)+" ");
//     }
//     System.out.println(" ");
// }

//Print the given pattern Alphabet Square
// a a a a  
// B B B B  
// c c c c  
// D D D D  
// for(int i = 1; i<=n; i++){
//     for(int j=1; j<=n; j++){
//       System.out.print((i%2!=0) ? (char)(i+96)+" ":(char)(i+64)+" ");
      
//     }
//     System.out.println(" ");
// }

// Print the given Pattern Star Triangle
// *  
// * *  
// * * *  
// * * * *  
// for(int i = 1; i<=n; i++){
//     for(int j=1; j<=i; j++){
//       System.out.print("*"+" ");
//     }
//     System.out.println(" ");
// }

// Print the given Pattern Number Triangle
// 1  
// 1 2  
// 1 2 3  
// 1 2 3 4 
// for(int i = 1; i<=n; i++){
//     for(int j=1; j<=i; j++){
//       System.out.print(j+" ");
//     }
//     System.out.println(" ");
//   }

// Print the given Alphabet Triangle
// A  
// A B  
// A B C  
// A B C D  
// for(int i = 1; i<=n; i++){
//     for(int j=1; j<=i; j++){
//       System.out.print((char)(j+64)+" ");
//     }
//     System.out.println(" ");
//   }

// Print the given Pattern Alphanumeric Triangle
// 1  
// A B  
// 1 2 3  
// A B C D  
// 1 2 3 4 5  
// for(int i = 1; i<=n; i++){
//     for(int j=1; j<=i; j++){
//       System.out.print((i%2!=0)?(j+" "):(char)(j+64)+" ");
//     }
//     System.out.println(" ");
//   }


// Print the given pattern Star Triangle Horizontally Flipped
// * * * *  
// * * *  
// * *  
// *  
//  for(int i = 1; i<=n; i++){
//     for(int j=n+1-i; j>=1; j--){
//       System.out.print("*"+" ");
//     }
//     System.out.println(" ");
//   }
  // Or
  // for(int i = 1; i<=n; i++){
  //   for(int j=1; j<=n-i+1; j++){
  //     System.out.print("*"+" ");
  //   }
  //   System.out.println(" ");
  // }


  //Print the given pattern Hallow Rectangle.
// * * * * * * *  
// *           *  
// *           *  
// *           *  
// * * * * * * *  
// for(int i=1; i<=row; i++){
//   for(int j=1; j<=col; j++){
//     System.out.print((i==1 || i==row || j==1 || j==col )? ("*"+" "):("  "));
//   }
//   System.out.println(" ");
// }

// Print the given pattern Star Plus
//row & colomn is odd
//     *      
//     *      
// * * * * *  
//     *      
//     *  
// for(int i=1; i<=row; i++){
//   for(int j=1; j<=col; j++){
//     System.out.print((i==row/2+1 || j==col/2+1)? ("*"+" "):("  "));
//   }
//   System.out.println(" ");
// }

// Print the given pattern Star Plus
//row & colomn is odd
// *       *  
//   *   *    
//     *      
//   *   *    
// *       *  
// for(int i=1; i<=row; i++){
//   for(int j=1; j<=col; j++){
//     System.out.print((i==j || i+j==6)? ("*"+" "):("  "));
//   }
//   System.out.println(" ");
// }

//  Print the given pattern Floyd's Triangle
// 1  
// 2 3  
// 4 5 6  
// 7 8 9 10 
// int a=1;
// for(int i=1; i<=row; i++){
//   for(int j=1; j<=i; j++){
//     System.out.print(a+" ");
//     a++;
//   }
//   System.out.println(" ");
// }

// Print the given Pattern Binary Triangle
// 1  
// 0 1  
// 1 0 1  
// 0 1 0 1 
// for(int i=1; i<=row; i++){
//   for(int j=1; j<=i; j++){
//     System.out.print(((i+j)%2==0)? ("1"+" "):("0"+" "));
//   }
//   System.out.println(" ");
// }

// Print the given pattern Star Triangle Vertically Flipped
//       *  
//     * *  
//   * * *  
// * * * *  
// for(int i=1; i<=n; i++){
//   for(int j=1; j<=n-i; j++){
// System.out.print(" "+" ");
//   }
// for(int j=1; j<=i; j++){
// System.out.print("*"+" ");
// }
//   System.out.println(" ");
// }
// for(int i=1; i<=n; i++){
//   for (int j=1; j<=n+i-1; j++){
//     System.out.print((i+j>n)? "*"+" ": "  ");
//   }
//   System.out.println(" ");
// }

// Print the pattern
// 1  
// 1 3  
// 1 3 5  
// 1 3 5 7  
// for(int i=1; i<=n; i++){
//   for(int j=1;j<=i; j++){
//     System.out.print(2*j-1+" ");
//   }
//   System.out.println(" ");
// }

// for(int i=1; i<=n; i++){
//   int a =1;
//   for(int j=1;j<=i; j++){
//     System.out.print(a+" ");
//     a+=2;
//   }
//   System.out.println(" ");
// }

// Print the given pattern
//       1  
//     1 2  
//   1 2 3  
// 1 2 3 4 
// for(int i=1; i<=n; i++){
// for(int j=1; j<=n-i; j++){
//   System.out.print("  ");
// }
//   for(int j=1; j<=i; j++){
// System.out.print(j +" ");
//   }

// System.out.println(" ");
// }

// Print the given pattern
//       A  
//     B B  
//   C C C  
// D D D D  
// Shivs-M
// for(int i=1; i<=n; i++){
// for(int j=1; j<=n-i; j++){
//   System.out.print("  ");
// }
//   for(int j=1; j<=i; j++){
// System.out.print( (char)(i+64)+" ");
//   }

// System.out.println(" ");
// }

// Print the given pattern
 //      * * * *  
//     * * * *  
//   * * * *  
// * * * * 
// for(int i=1; i<=n; i++){
// for(int j=1; j<=n-i; j++){
//   System.out.print("  ");
// }
//   for(int j=1; j<=n; j++){
// System.out.print("*"+" ");
//   }

// System.out.println(" ");
// }

// Print the given pattern
//       1 2 3 4  
//     1 2 3 4  
//   1 2 3 4  
// 1 2 3 4  
// for(int i=1; i<=n; i++){
// for(int j=1; j<=n-i; j++){
//   System.out.print("  ");
// }
//   for(int j=1; j<=n; j++){
// System.out.print(j+" ");
//   }

// System.out.println(" ");
// }
// Print the Given Pattern
//         1  2  3  4  5  
//       6 8 10 12 14  
//     16 19 22 25 28  
//   31 35 39 43 47  
// 51 56 61 66 71  
// int a=1;
// for(int i=1; i<=n; i++){
// for(int j=1; j<=n-i; j++){
//   System.out.print("  ");
// }
//   for(int j=1; j<=n; j++){
// System.out.print(a +" ");
// a+=i;
//   }

// System.out.println(" ");
// }

// Print the given Pattern
//       *  
//     * * *  
//   * * * * *  
// * * * * * * * 
// for(int i=1; i<=n; i++){
// for(int j=1; j<=n-i; j++){
//   System.out.print("  ");
// }
//   for(int j=1; j<=2*i-1; j++){
// System.out.print("*"+" ");

//   }

// System.out.println(" ");
// }
//Print the given pattern
//         *  
//       * * *  
//     * * * * *  
//   * * * * * * *  
// * * * * * * * * *  
//   * * * * * * *  
//     * * * * *  
//       * * *  
//         *  
// for(int i=1; i<=n; i++){
// for(int j=1; j<=n-i; j++){
//   System.out.print(" "+" ");
// }
//   for(int j=1; j<=2*i-1; j++){
// System.out.print("*"+" ");
//   }
// System.out.println(" ");
// } 

// int a=n-1;
// for(int i=1; i<=n-1; i++){
// for(int j=1; j<=i; j++){
//   System.out.print(" "+" ");
// }
// for(int j=1; j<=2*a-1; j++){
// System.out.print("*"+" ");
// }
// System.out.println(" ");
// a--;
//   }

// Print the given Pattern Bridge
// * * * * * * * * * * *  
// * * * * *   * * * * *  
// * * * *       * * * *  
// * * *           * * *  
// * *               * *  
// *                   *  
// for(int i=1; i<=2*n-1; i++){
//   System.out.print("*"+" ");
// }
// System.out.println(" ");
// for(int i=1; i<=n-1; i++){
// for(int j=1; j<=n-i; j++){
//   System.out.print("*"+" ");
// }

// for(int j=1;j<=2*i-1; j++){
// System.out.print(" "+ " ");
// }

// for(int j=1; j<=n-i; j++){
//   System.out.print("*"+" ");

// }
// System.out.println(" ");

// }

}
}