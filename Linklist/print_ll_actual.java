package Linklist;

public class print_ll_actual {

    public static class Node{
            int data;
            Node next;
            Node(int data){
                this.data=data;
            }
        }

    public static void printlist(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }


    public static void main(String[] args) {
        Node a=new Node(5);
        Node b=new Node(7);
        Node c=new Node(8);

        a.next=b;
        b.next=c;
        
        Node head=a;
        printlist(head);
    }
}
