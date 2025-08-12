package Stack;
class Stack1{
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node head;

    //isEmpty()
    public boolean isEmpty(){
        return head==null;
        //Time Complexity:O(1)
        //Space Complexity:O(1)
    }
    //push()
    public void push(int data){
        Node newNode=new Node(data);
        if(isEmpty()){
            head=newNode;
            return;
        }
        newNode.next=head;
        head=newNode;
        //Time Complexity:O(1)
        //Space Complexity:O(1)
    }
    //pop()
    public int pop(){
        if(isEmpty()){
            return -1;
        }
        int val=head.data;
        head=head.next;
        return val;
        //Time Complexity:O(1)
        //Space Complexity:O(1)
    }
    //peek()
     public int peek(){
        if(isEmpty()){
            return -1;
        }
        return head.data;
         //Time Complexity:O(1)
         //Space Complexity:O(1)
     }
}
public class Q3 {
    public static void main(String[] args) {
       Stack1 s=new Stack1();
       s.push(1);
       s.push(2);
       s.push(3);
       s.push(4);
       s.push(5);
       while (!s.isEmpty()){
           System.out.println(s.peek());
           s.pop();
       }
    }
}
