package LinkedList;

public class Q7 {
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node head;
    public Node findMid(Node head){
        int size=0;
        Node currNode=head;
        while (currNode!=null){
            size++;
            currNode=currNode.next;
        }
        int midIdx=size/2;
        Node temp=head;
        int i=0;
        while (i!=midIdx){
            temp=temp.next;
            i++;
        }
        return temp;

        //Time Complexity:O(N+N/2)=O(N)
        //Space Complexity:O(1)
    }
    public Node findMid1(Node head){
        Node slow=head;
        Node fast=head;
        while (fast!=null && fast.next!=null){
            slow=slow.next;//+1
            fast=fast.next.next;//+2
        }
        return slow;

        //Time Complexity:O(N/2)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        Q7 ll=new Q7();
        ll.head=ll.new Node(1);
        ll.head.next=ll.new Node(2);
        ll.head.next.next=ll.new Node(3);
        ll.head.next.next.next=ll.new Node(4);
        ll.head.next.next.next.next=ll.new Node(5);
        ll.head.next.next.next.next.next=ll.new Node(6);

        Node mid=ll.findMid(ll.head);
        System.out.println(mid.data);

        Node mid1=ll.findMid1(ll.head);
        System.out.println(mid1.data);
    }
}
