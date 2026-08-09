package Recursion;
import java.util.ArrayList;
import java.util.List;

public class GenerateParentheses {
   public static void main(String[] args) {
       List<String> ans = new ArrayList<>();
       parantheses(4,0,0,"",ans);
       System.out.println(ans);
   }
   public static void parantheses(int n, int l,int r, String src, List<String> ans){
        if(l==n && r==n){
         ans.add(src);
         return;
        }
         
      if(l<n) parantheses(n,l+1,r,src+"(",ans);
      if(r<l) parantheses(n,l,r+1,src+")",ans);
   }
} 


