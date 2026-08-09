package Recursion;
public class hcf {
  public static void main(String[] args) {
   System.out.println(helper(45,12));   
  }
  public static int hcf(int a,int b){ 
    if(a==0) 
    return b;
    return helper(b%a,a); 
  } 
  public static int helper(int a, int b){
return hcf(Math.min(a,b),Math.max(a,b));
  } 
}
