package LinkedList;

public class Q6 {
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    public Node head;

    public Node reverseLinkedList(Node head){

       //------------->Optimized approach

       Node prev=null;
       Node curr=head;
       Node next;
       while (curr!=null){
           next=curr.next;
           curr.next=prev;
           prev=curr;
           curr=next;
       }
       head=prev;
       return head;

       //Time Complexity:O(N)
       //Space Complexity:O(1)
    }

    public Node reverseLL(Node head){

        //----------------------->Brute force approach

        if(head==null||head.next==null){
            return head;
        }
        Node newNode=reverseLL(head.next);

        Node front=head.next;
        front.next=head;
        head.next=null;
        return newNode;

        //when head=5 then ll=5->null
        //when head=2 then ll=5->2->null
        //when head=3 then ll=5->2->3->null
        //when head=1 then ll=5->2->3->1->null

        //Time Complexity:O(N)
        //Space Complexity:O(N)-stack space
    }
    public void printList(Node head){
        if(head==null){
            System.out.println("null");
            return;
        }
        Node currNode=head;
        while(currNode!=null){
            System.out.print(currNode.data+"->");
            currNode=currNode.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Q6 ll=new Q6();
        ll.head=ll.new Node(1);
        ll.head.next=ll.new Node(3);
        ll.head.next.next=ll.new Node(2);
        ll.head.next.next.next=ll.new Node(5);

        ll.printList(ll.head);

        //----->Brute force approach

        ll.head=ll.reverseLL(ll.head);
        ll.printList(ll.head);

        //------->Optimized approach

        //ll.head=ll.reverseLinkedList(ll.head);
        //ll.printList(ll.head);
    }
}
