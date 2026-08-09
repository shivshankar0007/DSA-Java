package Recursion;
import java.util.ArrayList;
import java.util.Collections;

import java.util.List;

public class Substring {
  public static void main(String[] args) {
    String s ="abc";
      List<String> list = new ArrayList<>();
      subsets(s,"",0,list);
     Collections.sort(list);
      System.out.println(list);
  }  
  public static void subsets(String s, String ans, int idx, List<String> list){
       if(idx ==s.length()){
        //if(ans.length()!=0)
         list.add(ans);
        return;
       }
       char ch = s.charAt(idx);
       subsets(s,ans+ch,idx+1,list );
       subsets(s,ans, idx+1,list);
  }
}
