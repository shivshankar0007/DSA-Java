package String;

import java.util.Scanner;

public class StringBasics {
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter Your Full Name: ");
      String str = sc.nextLine();
      int sum = 0;
      for(int i = 0; i< str.length(); i++){
     char ch =  str.charAt(i);
     if( ch == 'a'|| ch == 'e'|| ch == 'i'|| ch == 'o'|| ch == 'u'|| ch == 'A'|| ch == 'E'|| ch == 'I'|| ch == 'O'|| ch == 'U')
        sum++;
      }
      System.out.println("No. of vowels : "+ sum);
  }  
}
