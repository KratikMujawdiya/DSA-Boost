package Stack;
import java.util.Stack;
class MinStack1{
   Stack<Integer>s;
   public MinStack1(){
     s=new Stack<>();
   }
   public void push(int val){
      s.push(val);
   }
   public void pop(){
       s.pop();
   }
   public int top(){
       return s.peek();
   }
   public int getMin(){
       Stack<Integer>temp=new Stack<>();
       int mini=s.peek();
       while (!s.isEmpty()){
           mini=Math.min(mini,s.peek());
           temp.push(s.pop());
       }
       while (!temp.isEmpty()){
           s.push(temp.pop());
       }
       return mini;

       //Time Complexity:O(N) for getMin() and O(1) for other operation
       //Space Complexity:O(N) for getMiN() and O(1) for other operation
   }
}
public class Q4_1 {
    public static void main(String[] args) {
        MinStack1 s=new MinStack1();
        s.push(-2);
        s.push(0);
        s.push(-3);
        System.out.println(s.getMin());
        s.pop();
        System.out.println(s.top());
        System.out.println(s.getMin());
    }
}
