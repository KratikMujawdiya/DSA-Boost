package LinkedList;

public class Q20 {
    public class Node{
        int data;
        Node next;
        Node prev;
        public Node(int data){
            this.data=data;
            this.next=null;
            this.prev=null;
        }
    }
    public Node head;
    public void addFirst(int data){
        Node newNode=new Node(data);
        if(head==null){
           head=newNode;
           return;
        }
        newNode.next=head;
        head.prev=newNode;
        head=newNode;
    }
    public void reverseList(){
        if(head==null||head.next==null){
            return;
        }
        Node prev=null;
        Node curr=head;
        Node next;
        while (curr!=null){
            next=curr.next;
            curr.next=prev;
            curr.prev=next;
            prev=curr;
            curr=next;
        }
        head=prev;
    }
    public void printList(Node head){
        if(head==null){
            System.out.println("Linked list is empty");
            return;
        }
        Node currNode=head;
        while (currNode!=null){
            System.out.print(currNode.data+"<->");
            currNode=currNode.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args) {
        Q20 dll=new Q20();
        dll.addFirst(5);
        dll.addFirst(4);
        dll.addFirst(3);
        dll.addFirst(2);
        dll.addFirst(1);
        dll.printList(dll.head);
        dll.reverseList();
        dll.printList(dll.head);
    }
}
