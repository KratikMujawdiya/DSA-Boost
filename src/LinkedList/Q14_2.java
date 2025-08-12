package LinkedList;

public class Q14_2 {
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node head;
    public Node deleteMiddle(Node head){
        if(head.next==null){
            head=null;
            return head;
        }
        Node prev=null;
        Node slow=head;
        Node fast=head;
        while (fast!=null && fast.next!=null){
            prev=slow;
            slow=slow.next;
            fast=fast.next.next;
        }
        prev.next=prev.next.next;
        return head;

        //Time complexity:O(N)
        //Space complexity:O(1)
    }
    public void printList(Node head){
        if(head==null){
            System.out.println("Linked list is empty.");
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
        Q14_2 ll=new Q14_2();
        ll.head=ll.new Node(1);
        ll.head.next=ll.new Node(3);
        ll.head.next.next=ll.new Node(4);
        ll.head.next.next.next=ll.new Node(7);
        ll.head.next.next.next.next=ll.new Node(1);
        ll.head.next.next.next.next.next=ll.new Node(2);
        ll.head.next.next.next.next.next.next=ll.new Node(6);
        ll.printList(ll.head);
        ll.head=ll.deleteMiddle(ll.head);
        ll.printList(ll.head);
    }
}
