package LinkList;
 class ListNode{
  int val;
   ListNode next;
   ListNode prev;
   ListNode(int val){
    this.val = val;
   }
 }
 class Doubly{
    ListNode head;
    ListNode tail;
    int size;

    void inserAtHead(int val){
        ListNode temp = new ListNode(val);
        if(head == null) head = tail = temp;
        else{
            temp.next = head;
            head.prev = temp;
            head = temp;
        }
        size++;

    }
    void inserAtTail(int val){
        ListNode temp = new ListNode(val);
        if(tail == null) head = tail = temp;
        else{
            tail.next = temp;
            temp.prev = tail;
            tail = temp;
        }
        size++;
    }
    void display(){
        ListNode temp = head;
        while(temp != null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println(" ");
    }
    void displayReverse(){
        ListNode temp = tail;
        while(temp != null){
            System.out.print(temp.val+" ");
            temp = temp.prev;
        }
        System.out.println(" ");
    }
    void deleteAtHead(){
        if (size <= 0){
       System.out.print("List is Empty!");
       return;
        }
     else if(size == 1){
         head = tail = null; 
        }
        else {
        head = head.next;
        head.prev = null;        
        }
        size--;
    }
    void deleteAtTail(){
        if (size <= 0){
       System.out.print("List is Empty!");
       return;
        }
     else if(size == 1){
         head = tail = null; 
        }
        else {
        tail = tail.prev;
         tail.next = null;       
        }
        size--;
    }
    }
 
public class DoublyLinlList {
   public static void main(String[] args) {
       Doubly list = new Doubly();
       list.inserAtHead(10);
       list.inserAtHead(20);
       list.inserAtHead(30);
       list.inserAtHead(40);
       list.display();
       //list.displayReverse();
       list.inserAtTail(50);
       list.display();
       //list.displayReverse();
       list.deleteAtHead();
       list.deleteAtTail();
       list.display();
   } 
}
