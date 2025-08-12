package LinkedList;

public class Q5 {
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node head;
    public void deleteNode(Node node) {
        //Here I have not given the access of head;
        node.data=node.next.data;
        node.next=node.next.next;
        //Time Complexity:O(1)
        //Space Complexity:O(1)
    }
    public void printList(Node head){
        if(head==null){
            System.out.println("null");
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
        Q5 ll=new Q5();
        ll.head=ll.new Node(4);
        ll.head.next=ll.new Node(5);
        ll.head.next.next=ll.new Node(1);
        ll.head.next.next.next=ll.new Node(9);
        ll.printList(ll.head);
        ll.deleteNode(ll.head.next);
        ll.printList(ll.head);
    }
}
