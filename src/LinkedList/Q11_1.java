package LinkedList;

import java.util.Stack;

public class Q11_1 {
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
        Stack<Integer>s=new Stack<>();
        Node temp=head;
        while (temp!=null){
            s.push(temp.data);
            temp=temp.next;
        }
        temp=head;
        while (temp!=null){
            if(temp.data!=s.peek()){
                return false;
            }
            s.pop();
            temp=temp.next;
        }
        return true;
        //Time Complexity:O(2*N)
        //Space Complexity:O(N)
    }
    public static void main(String[] args) {
       Q11_1 ll=new Q11_1();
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
