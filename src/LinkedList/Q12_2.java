package LinkedList;

public class Q12_2 {
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node head;
    public int findLength(Node slow,Node fast){
        int cnt=1;
        fast=fast.next;
        while (slow!=fast){
            cnt++;
            fast=fast.next;
        }
        return cnt;
    }
    public int findLoopLength(Node head){
        Node slow=head;
        Node fast=head;
        while (fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
              return findLength(slow,fast);
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Q12_2 ll=new Q12_2();
        ll.head=ll.new Node(1);
        ll.head.next=ll.new Node(2);
        ll.head.next.next=ll.new Node(3);
        ll.head.next.next.next=ll.new Node(4);
        ll.head.next.next.next.next=ll.new Node(5);
        ll.head.next.next.next.next.next=ll.head.next.next;
        int loop_length=ll.findLoopLength(ll.head);
        System.out.println(loop_length);
    }
}
