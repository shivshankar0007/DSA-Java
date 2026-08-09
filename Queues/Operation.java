package Queues;
import java.util.LinkedList;
import java.util.Queue;
public class Operation {
   public static void main(String[] args) {
       Queue<Integer> q = new LinkedList<>();
       q.add(100);
       q.add(200);
       q.add(300);
       q.add(400);
       System.out.println(q +" "+q.size());
       q.remove();
       System.out.println(q+" "+q.size());
       System.out.println(q.peek());
       System.out.println(q.remove());
       System.out.println(q+" "+q.size());
       System.out.println(q.peek());
   } 
}
