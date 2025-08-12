package Stack;
import java.util.Stack;
public class Q16 {
    public static String postfixToprefix(String postfix){
        Stack<String>stack=new Stack<>();
        for(int i=0; i<postfix.length(); i++){
            char ch=postfix.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                stack.push(ch+"");
            }else{
                String op1=stack.pop();
                String op2=stack.pop();
                stack.push(ch+op2+op1);
            }
        }
        return stack.peek();

        //Time complexity:O(N)
        //Space complexity:O(N)
    }
    public static void main(String[] args) {
        String postfix="AB-DE+F*/";
        String prefix=postfixToprefix(postfix);
        System.out.println(prefix);
    }
}
