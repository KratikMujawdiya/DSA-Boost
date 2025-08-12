package LinkedList;

public class Q19 {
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
    public int size;
    public void addFirst(int data){
        Node newNode=new Node(data);
        size++;
        if(head==null){
          head=newNode;
          return;
        }
        newNode.next=head;
        head.prev=newNode;
        head=newNode;
    }
    public int removeFirst(){
        if(head==null){
            System.out.println("Dll is empty.");
            return Integer.MIN_VALUE;
        }
        if(size==1){
            int val=head.data;
            head=null;
            size--;
            return val;
        }
        int val=head.data;
        head=head.next;
        head.prev=null;
        size--;
        return val;
    }

    public void printList(Node head){
       if(head==null){
           System.out.println("Dll is empty.");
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
        Q19 dll=new Q19();
        dll.addFirst(1);
        dll.addFirst(2);
        dll.addFirst(3);
        dll.addFirst(4);
        dll.addFirst(5);
        dll.printList(dll.head);
        System.out.println(dll.size);
        int removeElement=dll.removeFirst();
        System.out.println(removeElement);
        dll.printList(dll.head);
    }
}
