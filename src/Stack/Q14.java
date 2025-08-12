package Stack;
import java.util.Stack;
public class Q14 {
    public static String postfixToinfix(String s){
        Stack<String>stack=new Stack<>();
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                stack.push(ch+"");
            }else{
                String op1=stack.pop();
                String op2=stack.pop();
                stack.push("("+op2+ch+op1+")");
            }
        }
        return stack.peek();
    }
    public static void main(String[] args) {
       String s="abc+*d/";//"ab*c+";
       String ans=postfixToinfix(s);
       System.out.println(ans);
        //Time Complexity:O(N)
        //Auxiliary space:O(N)
    }
}
