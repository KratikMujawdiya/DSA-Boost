package LinkedList;

public class Q18 {
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node head;
    public Node merge(Node head1,Node head2){
        Node mergeLL=new Node(-1);
        Node temp=mergeLL;
        while (head1!=null && head2!=null){
            if(head1.data <= head2.data){
                temp.next=head1;
                head1=head1.next;
                temp=temp.next;
            }else{
                temp.next=head2;
                head2=head2.next;
                temp=temp.next;
            }
        }
        while (head1!=null){
            temp.next=head1;
            head1=head1.next;
            temp=temp.next;
        }
        while (head2!=null){
            temp.next=head2;
            head2=head2.next;
            temp=temp.next;
        }
        return mergeLL.next;
    }
    public Node mergeSort(Node head){
        if(head==null || head.next==null){
            return head;
        }
        //step-1:find mid
        Node slow=head;
        Node fast=head.next;//1st half ka last node
        while (fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        Node mid=slow;

        //step-2:left part sort and right part sort
        Node rightHead=mid.next;
        mid.next=null;
        Node left=mergeSort(head);
        Node right=mergeSort(rightHead);

        //step-3:merge
        return merge(left,right);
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
        Q18 ll=new Q18();
        ll.head=ll.new Node(5);
        ll.head.next=ll.new Node(4);
        ll.head.next.next=ll.new Node(3);
        ll.head.next.next.next=ll.new Node(2);
        ll.head.next.next.next.next=ll.new Node(1);
        ll.printList(ll.head);
        ll.head=ll.mergeSort(ll.head);
        ll.printList(ll.head);
    }
}
