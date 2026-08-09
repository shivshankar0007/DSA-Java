package LinkList;

import javax.print.attribute.standard.MediaSize;

 class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
 }
 class Linkedlist{
    Node head;
    Node tail;
    int size;
    // Linkedlist(){
    //     head = tail = null;
    // }
    void addAtTail(int val){
       Node temp = new Node(val);
       if(tail == null) head = tail = temp;
       else{
        tail.next = temp;
        tail = temp;
        
       } 
       size++;
    }
    
    void addAtHead(int val){
        Node tempted = new Node(val);
        if(head == null) tail = head = tempted;
        else{
         tempted.next = head;
         head = tempted;  
          
        }
        size++;
    }
   void deleteAthead(){
      if(head== null){
        System.out.println(" List is Empty ");
        return;
      }
    head = head.next;
    if(head == null) tail=null;
    size--;
    }
    void get( int idx){
     if(head==null || idx < 0 || idx >= size){
            throw new IndexOutOfBoundsException("Invalid Index: " + idx);
        }
        Node temp = head;
        for (int i = 1; i <= idx; i++) {
     temp = temp.next;   
    }
   //return temp.val;
    System.out.println(temp.val); 
}
    void display(){
    if(head == null) return;
    Node temp = head;
    while( temp != null){
  System.out.print(temp.val+" ");
    temp = temp.next;
    }
    System.out.println(" ");
    }
 }
public class LinkedListDataStructure {
   
   public static void main(String[] args) {
       
   
    Linkedlist ll = new Linkedlist();
    //ll.deleteAthead();
    ll.addAtTail(10);
    ll.addAtTail(20);
    ll.addAtTail(30);
    ll.addAtTail(40);
    ll.addAtTail(50);
    ll.display();
    ll.get(5);
    ll.addAtHead( 55);
    ll.display();
    ll.deleteAthead();
    ll.display();
    ll.deleteAthead();
    ll.display();
    System.out.println(ll.size);
   
}
}

