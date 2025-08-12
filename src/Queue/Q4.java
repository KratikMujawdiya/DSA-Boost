package Queue;
import java.util.LinkedList;
import java.util.Queue;
class Stack{
    Queue<Integer>q1=new LinkedList<>();
    Queue<Integer>q2=new LinkedList<>();

    //------->isEmpty()
    public boolean isEmpty(){
        return q1.isEmpty();
        //TC:O(1)
    }

    //------>push()
    public void push(int data){
        while(!q1.isEmpty()){
            q2.add(q1.remove());
        }
        q1.add(data);
        while (!q2.isEmpty()){
           q1.add(q2.remove());
        }
        //TC:O(N)
    }
    //------>pop()
    public int pop(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }
        return q1.remove();
        //TC:O(1)
    }
    //-------->peek()
    public int peek(){
         if(isEmpty()){
             System.out.println("Stack is empty");
             return -1;
         }
         return q1.peek();
        //TC:O(1)
    }
}
public class Q4 {
    public static void main(String[] args) {
      Stack s=new Stack();
      s.push(1);
      s.push(2);
      s.push(3);
      while (!s.isEmpty()){
          System.out.println(s.peek());
          s.pop();
      }
    }
}
