package Stack;
import java.util.Stack;
public class Q15 {
    public static String prefixToInfix(String prefix){
        Stack<String>stack=new Stack<>();
        for(int i=prefix.length()-1; i>=0; i--){
            char ch=prefix.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                stack.push(ch+"");
            }else{
                String op1=stack.pop();
                String op2=stack.pop();
                stack.push("("+op1+ch+op2+")");
            }
        }
        return stack.peek();

        //Time complexity:O(N)
        //Space complexity:O(N)
    }
    public static void main(String[] args) {
        String prefix="*+PQ-MN";
        String infix=prefixToInfix(prefix);
        System.out.println(infix);
    }
}
