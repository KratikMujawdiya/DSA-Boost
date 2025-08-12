package LinkedList;

public class Q3_b {
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node head;
    public int size;
    public void addFirst(int data){
        Node newNode=new Node(data);
        size++;
        if(head==null){
            head=newNode;
            return;
        }
        newNode.next=head;
        head=newNode;
    }
    public int removeLast(){
        if(head==null){
            System.out.println("LinkedList is empty.");
            return Integer.MAX_VALUE;
        }
        if(size==1){
            int val=head.data;
            head=null;
            return val;
        }
        Node temp=head;
        int i=0;
        while (i<size-2){
            temp=temp.next;
            i++;
        }
        int val=temp.next.data;
        temp.next=null;
        size--;
        return val;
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
        Q3_b ll=new Q3_b();
        ll.addFirst(5);
        ll.addFirst(4);
        ll.addFirst(3);
        ll.addFirst(2);
        ll.addFirst(1);

        ll.printList(ll.head);
        System.out.println(ll.size);

        int removeLastElement=ll.removeLast();
        System.out.println(removeLastElement);
        ll.printList(ll.head);
        System.out.println(ll.size);
    }
}
