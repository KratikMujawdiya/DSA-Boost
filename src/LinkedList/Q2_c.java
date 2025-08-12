package LinkedList;

public class Q2_c {
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node head;

    public void add(int idx, int data){
       Node newNode=new Node(data);
       if(head==null){
           head=newNode;
           return;
       }
       int i=0;
       Node temp=head;
       while (i<idx-1){
          temp=temp.next;
          i++;
       }
       newNode.next=temp.next;
       temp.next=newNode;

       //Time Complexity:O(N)
       //Space Complexity:O(1)
    }
    public void printList(Node head){
        if(head==null){
            System.out.println("null");
            return;
        }
        Node currNode=head;
        while (currNode!=null){
            System.out.print(currNode.data+"->");
            currNode=currNode.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args) {
        Q2_c ll=new Q2_c();
        ll.head=ll.new Node(1);
        ll.head.next=ll.new Node(2);
        ll.head.next.next=ll.new Node(3);
        ll.head.next.next.next=ll.new Node(4);
        ll.head.next.next.next.next=ll.new Node(6);
        ll.head.next.next.next.next.next=ll.new Node(7);
        ll.printList(ll.head);
        ll.add(4,5);
        ll.printList(ll.head);
    }
}
