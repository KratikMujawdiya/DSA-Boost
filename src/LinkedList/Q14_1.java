package LinkedList;

public class Q14_1 {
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

        //------------------->Brute force approach

        int size=0;
        Node currNode=head;
        while (currNode!=null){
            size++;
            currNode=currNode.next;
        }
        //middle on size/2
        int i=0;
        Node prev=null;
        Node curr=head;
        while (i!=size/2){
            prev=curr;
            curr=curr.next;
            i++;
        }
        prev.next=prev.next.next;
        return head;

        //Time Complexity:O(N)+O(N/2)=O(N)
        //Space Complexity:O(1)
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
       Q14_1 ll=new Q14_1();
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
