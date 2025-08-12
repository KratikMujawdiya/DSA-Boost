package LinkedList;

import java.util.HashMap;

public class Q9_1 {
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

        HashMap<Node,Integer> map=new HashMap<>();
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

    public void removeCycle(Node head){

        //step-1:detect a cycle and if cycle exist then find prev(last node)
        boolean isCycle=false;
        Node temp=head;
        HashMap<Node,Integer>map=new HashMap<>();
        Node prev=null;
        while (temp!=null){
            if(map.containsKey(temp)){
                isCycle=true;
                break;
            }else{
                prev=temp;
                map.put(temp,1);
            }
            temp=temp.next;
        }
        if(isCycle==false){
            return;
        }
        //step-2
        prev.next=null;
    }

    public static void main(String[] args) {
        Q9_1 ll=new Q9_1();
        ll.head=ll.new Node(3);
        ll.head.next=ll.new Node(2);
        ll.head.next.next=ll.new Node(0);
        ll.head.next.next.next=ll.new Node(4);
        ll.head.next.next.next.next=ll.head.next;

        //Brute force approach
        boolean ans= ll.isCycle(ll.head);
        System.out.println((ans==true)?"Cycle exist":"Cycle does not exist");

        ll.removeCycle(ll.head);

        boolean ans1= ll.isCycle(ll.head);
        System.out.println((ans1==true)?"Cycle exist":"Cycle does not exist");
    }
}
