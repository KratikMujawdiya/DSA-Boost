package LinkedList;

public class Q9_2 {
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node head;
    public boolean isCycle(Node head){
        Node slow=head;
        Node fast=head;
        while (fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                return true;
            }
        }
        return false;

        //Time Complexity:O(N)
        //Space Complexity:O(1)
    }
    public void removeCycle(Node head){

        //------------>Optimized approach

        //Step-1:Detect cycle
        boolean isCycle=false;
        Node slow=head;
        Node fast=head;
        while (fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                isCycle=true;
                break;
            }
        }
        if(isCycle==false){
            return;
        }
        //Step-2:Find again meeting point after placing slow on head
        Node prev=null;
        slow=head;
        while (slow!=fast){
            prev=fast;
            slow=slow.next;
            fast=fast.next;
        }
        //Step-3:Last node ka next null ko point kardo
        prev.next=null;

        //Time Complexity:O(N)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        Q9_2 ll=new Q9_2();
        ll.head=ll.new Node(3);
        ll.head.next=ll.new Node(2);
        ll.head.next.next=ll.new Node(0);
        ll.head.next.next.next=ll.new Node(4);
        ll.head.next.next.next.next=ll.head.next;

        boolean ans= ll.isCycle(ll.head);
        System.out.println((ans==true)?"Cycle exist":"Cycle does not exist");

        ll.removeCycle(ll.head);

        boolean ans1= ll.isCycle(ll.head);
        System.out.println((ans1==true)?"Cycle exist":"Cycle does not exist");
    }
}
