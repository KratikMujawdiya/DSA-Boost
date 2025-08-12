package Queue;
import java.util.Stack;
class Queue2{
   Stack<Integer>s1=new Stack<>();
   Stack<Integer>s2=new Stack<>();

   //----->isEmpty()
    public boolean isEmpty(){
        return s1.isEmpty();
        //TC:O(1)
    }

    //---->add()
    public void add(int data){
        while (s1.isEmpty()){
            s2.push(s1.pop());
        }
        s1.push(data);
        while (s2.isEmpty()){
            s1.push(s2.pop());
        }
        //TC:O(N)
    }

    //---->remove
    public int remove(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }
        return s1.pop();
        //TC:O(1)
    }

    //---->peek()
    public int peek(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }
        return s1.peek();
        //TC:O(1)
    }
}
public class Q3 {
    public static void main(String[] args) {
        Queue2 q=new Queue2();
        q.add(1);
        q.add(2);
        q.add(3);
        while (!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
}
