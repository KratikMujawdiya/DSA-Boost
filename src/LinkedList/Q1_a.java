package LinkedList;

public class Q1_a {
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node head;//In starting it it will be "null"
    public Node tail;//In starting it it will be "null"

    public void printList(Node head){
        if(head==null){
            System.out.print("null");
            return;
        }
        Node currNode=head;
        while (currNode!=null){
            System.out.print(currNode.data+"->");
            currNode=currNode.next;
        }
        System.out.print("null");
    }

    public static void main(String[] args) {
        Q1_a ll=new Q1_a();
        ll.head=ll.new Node(1);
        ll.head.next=ll.new Node(2);
        ll.head.next.next=ll.new Node(3);
        ll.head.next.next.next=ll.new Node(4);
        ll.head.next.next.next.next=ll.new Node(5);
        ll.printList(ll.head);
    }
}
