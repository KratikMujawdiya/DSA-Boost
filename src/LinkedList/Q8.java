package LinkedList;

import java.util.HashMap;

public class Q8 {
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

        //-------------->Brute force approach

        HashMap<Node,Integer>map=new HashMap<>();
        Node temp=head;
        while (temp!=null){//O(N)
            if(map.containsKey(temp)){//logN
                return true;
            }else{
                map.put(temp,1);//logN
            }
            temp=temp.next;
        }
        return false;

        //Time Complexity:O(N*2*logN)
        //Space Complexity:O(N)
    }
    public boolean isCycle2(Node head){

        //-------------->Optimized approach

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
    public static void main(String[] args) {
       Q8 ll=new Q8();
       ll.head=ll.new Node(3);
       ll.head.next=ll.new Node(2);
       ll.head.next.next=ll.new Node(0);
       ll.head.next.next.next=ll.new Node(4);
       ll.head.next.next.next.next=ll.head.next;

       //Brute force approach
       boolean ans= ll.isCycle(ll.head);
       if(ans){
           System.out.println("Cycle exist");
       }else{
           System.out.println("Cycle does not exist");
       }

       //Optimized approach
        boolean ans1= ll.isCycle2(ll.head);
        if(ans1){
            System.out.println("Cycle exist");
        }else{
            System.out.println("Cycle does not exist");
        }
    }
}
