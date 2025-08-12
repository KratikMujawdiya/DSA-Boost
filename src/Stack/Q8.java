package Stack;
import java.util.Stack;
public class Q8 {
    public static boolean isDuplicateParenthesis(String str){
        Stack<Character>s=new Stack<>();
        for(int i=0; i<str.length(); i++){
            char ch=str.charAt(i);
            if(ch==')'){
                int count=0;
                while (s.peek()!='('){
                    s.pop();
                    count++;
                }
                if(count<1){
                    return true;
                }else{
                    s.pop();
                }
            }else{
                //Operator/operand/open parenthesis
                s.push(ch);
            }
        }
        return false;
    }
    public static void main(String[] args) {
        String s="((a+b))";//"(a-b)";
        boolean ans=isDuplicateParenthesis(s);
        if(ans){
            System.out.println("Duplicate parenthesis present");
        }else{
            System.out.println("Duplicate parenthesis doesn't present");
        }
    }
}
