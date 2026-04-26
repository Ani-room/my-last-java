package Linklist;

public class print_ll {

    public static class Node{ //creation
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static void main(String[] args) {
        Node a=new Node(2);
        Node b=new Node(5);
        Node c=new Node(6);
        
        a.next=b;
        b.next=c;

        Node temp=a;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
        //System.out.println("null");
    }
}
