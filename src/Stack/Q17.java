package Stack;
import java.util.Stack;
public class Q17 {
    public static String prefixToPostfix(String prefix){
        Stack<String>stack=new Stack<>();
        for(int i=prefix.length()-1; i>=0; i--){
            char ch=prefix.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                stack.push(ch+"");
            }else{
                String op1=stack.pop();
                String op2=stack.pop();
                stack.push(op1+op2+ch);
            }
        }
        return stack.peek();

        //Time Complexity:O(N)
        //Space Complexity:O(N)
    }
    public static void main(String[] args) {
        String prefix="/-AB*+DEF";
        String postfix=prefixToPostfix(prefix);
        System.out.println(postfix);
    }
}
