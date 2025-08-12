package Stack;
import java.util.Stack;
public class Q6 {
    public static void pushAtBottom(Stack<Integer>s,int element){
         if(s.isEmpty()){
             s.push(element);
             return;
         }
         int top=s.pop();
         pushAtBottom(s,element);
         s.push(top);
    }
    public static void reverseStack(Stack<Integer>s){

        //-------------------->Brute force approach

        //Base Case
        if(s.isEmpty()){
            return;
        }
        //Work
        int top=s.pop();
        //Recursive call
        reverseStack(s);
        pushAtBottom(s,top);
        //Time Complexity:O(N2)
        //Space Complexity:O(N) call stack
    }
    public static void main(String[] args) {
        Stack<Integer>s=new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        s.push(5);
        System.out.println(s);
        reverseStack(s);
        System.out.println(s);

        //---------->Optimized approach

        System.out.println("Using another way:-");
        Stack<Integer>s1=new Stack<>();
        while (!s.isEmpty()){
            s1.push(s.pop());
        }
        System.out.println(s1);
        //Time Complexity:O(N)
        //Space Complexity:O(N)
    }
}
