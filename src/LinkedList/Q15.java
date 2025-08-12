package LinkedList;

public class Q15 {
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node head;
    public void deleteDuplicates(Node head){
        if(head==null||head.next==null){
            return;
        }
        Node currNode=head;
        while(currNode!=null && currNode.next!=null){
            if(currNode.data==currNode.next.data){
                currNode.next=currNode.next.next;
            }else{
                currNode=currNode.next;
            }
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
    public static void main(String args[]){
       Q15 ll=new Q15();
       ll.head=ll.new Node(1);
       ll.head.next=ll.new Node(1);
       ll.head.next.next=ll.new Node(2);
       ll.head.next.next.next=ll.new Node(3);
       ll.head.next.next.next.next=ll.new Node(3);
       ll.printList(ll.head);
       ll.deleteDuplicates(ll.head);
       ll.printList(ll.head);
    }
}
