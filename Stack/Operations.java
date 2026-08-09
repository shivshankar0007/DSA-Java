package Stack;
import java.util.Stack;
public class Operations {
    public static void main(String[] args) {
  Stack<Integer> st = new Stack<>(); 
  Stack<Integer> st1 = new Stack<>();
  Stack<Integer> st2 = new Stack<>();

  //System.out.println(st.isEmpty());
  //System.out.println(st.size() == 0);
   st.push(50);
   st.push(40);
    st.push(30);
    st.push(20);
    st.push(10);
   // System.out.println(st.peek());
   // System.out.println(st.pop());
   // System.out.println(st.peek());
   // System.out.println(st.isEmpty());
    System.out.println(st);
    while(st.size() > 0){
        int top = st.pop();
    //    System.out.print(top+" ");
        st1.push(top);
    }

    while(st1.size() > 0){
       int top = st1.pop();
       //System.out.print(top+" ");
        st2.push(top);
    }
    while(st2.size() > 0){
        st.push(st2.pop());
    }
     System.out.println(st);

            int idx = 2;
     while(st.size() > idx +1){
        st1.push(st.pop());
     }
     int ele = 1;
     System.out.println(st.peek());
   // st.pop();
     st.push(ele);
     while(st1.size() > 0){
        st.push(st1.pop());

     }
     System.out.println(st);







    }
}
