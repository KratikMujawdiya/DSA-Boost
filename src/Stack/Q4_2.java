package Stack;
import java.util.Stack;
class  MinStack {
    Stack<Integer>allData;
    Stack<Integer>minData;
    public MinStack() {
        allData=new Stack<>();
        minData=new Stack<>();
    }

    public void push(int val) {
        allData.push(val);
        if(minData.size()==0||val<=minData.peek()){
            minData.push(val);
        }
    }

    public void pop() {
        if(allData.isEmpty()){
            return;
        }
        int top = allData.pop();
        if (top == minData.peek()) {
            minData.pop();
        }
    }
    public int top() {
        return allData.peek();
    }

    public int getMin() {
        if(minData.size()==0){
            System.out.println("Stack underflow");
            return -1;
        }else{
            return minData.peek();
        }
    }
    //Time Complexity:O(1) for all Operation
    //Space Complexity:O(N)
}
public class Q4_2 {
    public static void main(String args[]){
       MinStack s=new MinStack();
       s.push(-2);
       s.push(0);
       s.push(-3);
        System.out.println(s.getMin());
        s.pop();
        System.out.println(s.top());
        System.out.println(s.getMin());
    }
}
