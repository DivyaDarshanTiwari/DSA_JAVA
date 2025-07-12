package LL;

    class Node{
    public int val;
    public Node next;
    Node(int val, Node next){
        this.val = val;
        this.next = next;
    }
    Node(int val){
        this.val = val;
        this.next = null;
    }
    }

public class linkedList{

    Node head = null;

    public void print(){
        if(head == null){
            System.out.println("THe list is empty");
            return;
        }
        Node temp = head;
        while(temp!=null){
            System.out.println(temp.val);
            temp = temp.next;
        }
    }

    public void insertAtHead(int value){
        Node newNode = new Node(value);
        if(head == null){
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;

    }
    public void insertAtTail(int value){
        Node newNode = new Node(value);
        if(head == null){
            head = newNode;
            return;
        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;
    }

    public void reverse(){
        if(head == null || head.next == null){
            return;
        }
        Node prev = null;
        Node curr = head;
        while(curr!=null){
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }
    public static void main(String[]args){
        linkedList ll = new linkedList();
        ll.insertAtHead( 0);
        ll.insertAtHead( 0);
        ll.insertAtHead( 0);
        ll.insertAtHead( 1);
        ll.insertAtTail(11);
        ll.insertAtHead( 30);
        ll.insertAtTail(12);
        ll.print();
        System.out.println("");
        ll.reverse();
        ll.print();
    }

}