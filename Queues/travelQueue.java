package Queues;
import java.util.LinkedList;
import java.util.Queue;
public class travelQueue {
   public static void main(String[] args) {
    Queue<Integer> q = new LinkedList<>();
    q.add(10);
    q.add(20);
    q.add(30);
    q.add(40);
    q.add(50);
    // for(int i = 0; i < q.size(); i++){
    //    System.out.print(q.peek()+" ");
    //     q.add(q.remove());
    // }
    System.out.println(q);   
     int ele = 60;
     int j = 3;
    int  n =q.size();   
    for(int i = 0; i < j-1; i++){
        q.add(q.remove());
    }
    q.add(ele);
   
    for(int i = 0; i <= n - j; i++){
         q.add(q.remove());
    }
    for(int i = 0; i < q.size(); i++){
       System.out.print(q.peek()+" ");
        q.add(q.remove());
     }
}
}