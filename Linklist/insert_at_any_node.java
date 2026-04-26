package Linklist;

public class insert_at_any_node {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }

    public static class Linkedlist{
        Node head=null;
        Node tail=null;
        void insertAtAnyNode(int val){
            Node newNode=new Node(val);
            if(head==null){
                head=newNode;
                tail=newNode;
            }
            else{
                newNode.next=head;
                head=newNode;
            }
        }

        void display(){
            Node temp=head;
            while(temp!=null){
                System.out.println(temp.data);
                temp=temp.next;
            }
        }
    }

    public static void main(String[] args) {
        Linkedlist ll = new Linkedlist();
        ll.insertAtBeg(1);
        ll.insertAtBeg(2);
        ll.insertAtBeg(3);
        ll.display();
    }
}
