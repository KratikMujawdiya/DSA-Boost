package LinkedList;

public class Q10 {
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node head;
    public Node removeNthNode(Node head,int n){
        int size=0;
        Node currNode=head;
        while(currNode!=null){
            size++;
            currNode=currNode.next;
        }
        if(size==n){
            head=head.next;
            return head;
        }
        Node temp=head;
        Node newHead=temp;
        int i=0;
        //I know that my ans is on size-n place you can see by dry run
        while(i!=size-n-1){
            temp=temp.next;
            i++;
        }
        temp.next=temp.next.next;
        return newHead;
    }
    public void printList(Node head){
        if(head==null||head.next==null){
            System.out.println("LinkedList is empty.");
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
        Q10 ll=new Q10();
        ll.head=ll.new Node(1);
        ll.head.next=ll.new Node(2);
        ll.head.next.next=ll.new Node(3);
        ll.head.next.next.next=ll.new Node(4);
        ll.head.next.next.next.next=ll.new Node(5);
        ll.printList(ll.head);
        Node newHead=ll.removeNthNode(ll.head,2);
        ll.printList(ll.head);
    }
}
