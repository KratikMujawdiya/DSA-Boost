package LinkedList;

public class Q16 {
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node head;
    public void reorderList(Node head){
        //step-1:find mid(1st half ka last node)
        Node slow=head;
        Node fast=head.next;
        while (fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        Node mid=slow;
        //step-2:reverse second half
        Node prev=null;
        Node curr=mid.next;
        mid.next=null;
        Node next;
        while (curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        //step-3:alternating merging
        Node left=head,right=prev;
        Node nextL,nextR;
        while (left!=null && right!=null){
            nextL=left.next;
            left.next=right;
            nextR=right.next;
            right.next=nextL;

            left=nextL;
            right=nextR;
        }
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
       Q16 ll=new Q16();
        ll.head=ll.new Node(1);
        ll.head.next=ll.new Node(2);
        ll.head.next.next=ll.new Node(3);
        ll.head.next.next.next=ll.new Node(4);
        ll.head.next.next.next.next=ll.new Node(5);
        ll.head.next.next.next.next.next=ll.new Node(6);

        ll.printList(ll.head);

        ll.reorderList(ll.head);

        ll.printList(ll.head);
    }
}
