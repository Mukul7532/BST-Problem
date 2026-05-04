//import java.util.*;
public class LinkedList {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;

        }
    }
    public static Node head ;
    public static Node tail ;


    // ADD in first
    public void addfirst(int data){
        // Step 1 - Create a new Node
        Node newNode = new Node(data);
        if(head==null){
            head=tail=newNode;
            return;
        }

        //Step 2 -NewNode next  = head
        newNode.next = head;

        // Step 3 - head = NewNode
        head = newNode;

    }

    // ADD in Last
    public void addlast(int data){
        Node newNode = new Node(data);
        if(head ==null){
            head=tail=newNode;
            return;
        }
        tail.next=newNode;
        tail=newNode;
    }
    public static void printList() {
        //System.out.println("Program started");
        Node current = head;
        while (current != null) {
            System.out.println("Visiting node: " + current.data);

            current = current.next;
        }
        System.out.println("End of list");

    }

    public void print(){
        if(head==null){
            System.out.print("LinkedList is empty ");
            return;
        }
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp= temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
       //System.out.println("Program started");

       LinkedList ll = new LinkedList();
       ll.print();
       ll.addfirst(1);
       ll.print();
       ll.addfirst(2);
       ll.print();
       ll.addlast(3);
       ll.print();
       ll.addlast(4);
       ll.print();
      // LinkedList.printList();  // Add this line
    }

}
