package LinkedList;

import java.util.HashMap;

public class Q12_1 {
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node head;
    public int findLoopLength(Node head){

        //------------->Brute force approach

         HashMap<Node,Integer>map=new HashMap<>();
         Node temp=head;
         int timer=0;
         while (temp!=null){
             if(map.containsKey(temp)){
               return timer-map.get(temp);
             }
             map.put(temp,timer);
             temp=temp.next;
             timer++;
         }
         return -1;
         //Time Complexity:O(N*logN)
        //Space Complexity:O(N)
    }
    public static void main(String[] args) {
       Q12_1 ll=new Q12_1();
       ll.head=ll.new Node(1);
       ll.head.next=ll.new Node(2);
       ll.head.next.next=ll.new Node(3);
       ll.head.next.next.next=ll.new Node(4);
       ll.head.next.next.next.next=ll.new Node(5);
       ll.head.next.next.next.next.next=ll.head.next.next;
       int loop_length=ll.findLoopLength(ll.head);
       System.out.println(loop_length);
    }
}
