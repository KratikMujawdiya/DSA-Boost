package Stack;
import java.util.Stack;
public class  Q12 {
    public static int priority(char ch){
        if(ch=='^'){
            return 3;
        }else if(ch=='*'||ch=='/'){
            return 2;
        }else if(ch=='+'||ch=='-'){
            return 1;
        }else{
            return -1;
        }
    }
    public static String infixToPostfix(String s){
       String ans=new String("");
       Stack<Character>stack=new Stack<>();
       for(int i=0; i<s.length(); i++){
           char ch=s.charAt(i);
           if(Character.isLetterOrDigit(ch)){//Operand
              ans=ans+ch;
           }
           else if(ch=='('){//opening
               stack.push(ch);
           }
           else if(ch==')'){//closing
               while (!stack.isEmpty() && stack.peek()!='('){
                   ans=ans+stack.peek();
                   stack.pop();
               }
               stack.pop();//opening bracket remove
           }
           else{//operator
               while (!stack.isEmpty() && priority(ch)<=priority(stack.peek())){
                   ans=ans+stack.peek();
                   stack.pop();
               }
               //if(priority(ch)>priority(s.peek()) then push + after while end coming char
               stack.push(ch);
           }
       }
        while (!stack.isEmpty()) {
            if (stack.peek() == '(')
                return "Invalid Expression";
            ans=ans+stack.pop();
        }
        return ans;
    }
    public static void main(String[] args) {
        String s="(p+q)*(m-n)";
        System.out.println("Infix expression:"+s);
        System.out.println("Prefix expression:"+infixToPostfix(s));
        //Time Complexity:O(N)
        //Auxiliary space:O(N)
    }
}
