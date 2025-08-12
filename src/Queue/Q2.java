package Queue;
class Queue1{
   public class Node{
       int data;
       Node next;
       public Node(int data){
           this.data=data;
           this.next=null;
       }
   }
   public Node head;
   public Node tail;

   //------------>isEmpty()
    public boolean isEmpty(){
        return head==null && tail==null;
        //TC:O(1)
    }

    //---------->add()
    public void add(int data){
       Node newNode=new Node(data);
       if(head==null){
           head=tail=newNode;
           return;
       }
       //Queue me piche se ya rear se insert hota hai
       tail.next=newNode;
       tail=newNode;
        //TC:O(1)
    }

    //-------->remove()
    public int remove(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }
        int front=head.data;
        if(tail==head){
            tail=head=null;
        }else{
          head=head.next;
        }
        return front;
        //TC:O(1)
    }

    //----->peek()
    public int peek(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }
        return head.data;
        //TC:O(1)
    }

}
public class Q2 {
    public static void main(String[] args) {
         Queue1 q=new Queue1();
         q.add(1);
         q.add(2);
         q.add(3);
         q.add(4);
         q.add(5);
         while (!q.isEmpty()){
             System.out.println(q.peek());
             int rem=q.remove();
             System.out.println("Removed:"+rem);
         }
    }
}
