package LinkList;

//import java.util.Scanner;

class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}

public class DisplayList {
    // public static void displayRec(Node head){
    //    if(head==null) return;
       
    //     System.out.print(head.val+" ");
    //     displayRec(head.next);
//}

private static int get(Node head, int idx){
    for (int i = 1; i <= idx; i++) {
     head = head.next;   
    }
    return head.val;
}


    // public static void display(Node head){
    // Node temp = head;
    // while(temp!=null){
    //     System.out.print(temp.val+" ");
    //     temp = temp.next;
    // }
    // System.out.println(" ");
    // }
    public static void main(String[] args) {
       // Scanner sc = new Scanner(System.in);
  Node a = new Node(10); 
   Node b = new Node(20);
   Node c = new Node(30); 
   Node d = new Node(40); 
   Node e = new Node(50); 
   Node f = new Node(60); 
   a.next = b;
   b.next = c;
   c.next = d;
   d.next = e;
   e.next = f;
   System.out.println(get(a,5));
    }
}
