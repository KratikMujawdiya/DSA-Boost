package LinkedList;

public class Q17 {
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node head;
    public Node rotateRight(Node head, int k) {
        if(head==null || k==0){
            return head;
        }
        //step-1:find tail node and size
        Node tail=head;
        int size=1;
        while(tail.next!=null){
            size++;
            tail=tail.next;
        }

        //step-2:check k places
        if(k%size==0){
            return head;
        }
        //if k is greater than size of linked list
        k=k%size;

        //step-3:connect last node to the first node of linked list
        tail.next=head;

        //step-4:find newLast Node which is placed on size-k position
        int i=1;
        Node currNode=head;
        while(currNode!=null){
            if(i==size-k){
                break;
            }
            currNode=currNode.next;
            i++;
        }
        Node newLastNode=currNode;

        //Step-5:My new head=newLastNode.next
        head=newLastNode.next;

        //step-6:set newLastNode.next=null
        newLastNode.next=null;

        return head;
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
        Q17 ll=new Q17();
        ll.head=ll.new Node(1);
        ll.head.next=ll.new Node(2);
        ll.head.next.next=ll.new Node(3);
        ll.head.next.next.next=ll.new Node(4);
        ll.head.next.next.next.next=ll.new Node(5);
        ll.printList(ll.head);
        int k=2;
        ll.head=ll.rotateRight(ll.head,k);
        ll.printList(ll.head);
    }
}
