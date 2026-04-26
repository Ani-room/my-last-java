package Linklist;
//1 2 3 -> 4
public class insert_AT_end {
    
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
        void insertAtend(int val){
            Node newNode=new Node(val);
            if(head==null){
                head=newNode;
                tail=newNode;
            }
            else{
                tail.next=newNode;
                tail=newNode;
            }
        }

        void display(){
            while(head!=null){
                System.out.println(head.data);
                head=head.next;
            }
        }
    }
    public static void main(String[] args) {
       Linkedlist ll=new Linkedlist();
       ll.insertAtend(1);
       ll.insertAtend(2);
        ll.display();
    }
}
