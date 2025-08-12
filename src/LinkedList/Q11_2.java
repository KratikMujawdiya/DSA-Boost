package LinkedList;

public class Q11_2 {
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node head;
    public boolean checkPalindrome(Node head){
        if(head==null||head.next==null){
            return true;
        }
        //Step-1:find mid node
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        Node mid=slow;
        //Step-2:Reverse 2nd half
        Node prev=null;
        Node curr=mid;
        Node next;
        while (curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }

        //Step-3:
        Node right=prev;
        Node left=head;
        while (right!=null){
            if(left.data!=right.data){
                return false;
            }
            left=left.next;
            right=right.next;
        }
        return true;

        //Time Complexity:O(N)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        Q11_2 ll=new Q11_2();
        ll.head=ll.new Node(1);
        ll.head.next=ll.new Node(2);
        ll.head.next.next=ll.new Node(2);
        ll.head.next.next.next=ll.new Node(1);

        boolean ans=ll.checkPalindrome(ll.head);
        if(ans){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not palindrome");
        }
    }
}
