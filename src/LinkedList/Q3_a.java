package LinkedList;

public class Q3_a {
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
    public int removeFirst(){
        if(head==null){
            System.out.println("LinkedList is empty.");
            return Integer.MAX_VALUE;
        }
        if(size==1){
            int val=head.data;
            head=null;
            size--;
            return val;
        }
        int val=head.data;
        head=head.next;
        size--;
        return val;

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
        Q3_a ll=new Q3_a();
        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(3);
        ll.addFirst(4);
        ll.addFirst(5);

        ll.printList(ll.head);
        System.out.println(ll.size);

        int removeElementValue=ll.removeFirst();
        System.out.println("removeElementValue:"+removeElementValue);

        ll.printList(ll.head);
        System.out.println(ll.size);
    }
}
