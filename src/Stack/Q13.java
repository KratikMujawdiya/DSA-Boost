package Stack;
import java.util.Stack;
public class  Q13 {
    public static int priority(char op){
        if(op=='^')
            return 3;
        else if (op=='*'||op=='/')
            return 2;
        else if(op=='+'||op=='-')
            return 1;
        else
            return -1;
    }
    public static String infixToPostfix(String infix){
       String ans=new String("");
       Stack<Character>stack=new Stack<>();
       for(int i=0; i<infix.length(); i++){
           char ch=infix.charAt(i);
           if(Character.isLetterOrDigit(ch)){
               ans=ans+ch;
           }
           else if(ch=='('){
               stack.push(ch);
           }
           else if(ch==')'){
               while (!stack.isEmpty() && stack.peek()!='('){
                   ans=ans+ stack.peek();
                   stack.pop();
               }
               stack.pop();
           }else{
               while (!stack.isEmpty() && priority(ch)<=priority(stack.peek())){
                   ans=ans+stack.peek();
                   stack.pop();
               }
               stack.push(ch);
           }
       }
       while (!stack.isEmpty()){
           ans=ans+ stack.pop();
       }
       return ans;
    }
    public static String infixToPrefix(String infix){
        //step-1:reverse given string
        StringBuilder sb=new StringBuilder(infix);
        infix=sb.reverse().toString();

        //step-2:'('->')' && ')'->'('
        char chars[]=infix.toCharArray();
        for(int i=0; i<chars.length; i++){
            if(chars[i]=='('){
               chars[i]=')';
            } else if (chars[i]==')') {
                chars[i]='(';
            }
        }
        infix=String.valueOf(chars);

        //step-3:infix to postfix
         String ans=infixToPostfix(infix);
         StringBuilder postfix=new StringBuilder(ans);

         //step-4:reverse postfix and convert to prefix
         return postfix.reverse().toString();
    }
    public static void main(String[] args) {
        String s="(a-b/c)*(a/k-l)";
        String ans=infixToPrefix(s);
        System.out.println(ans);

        //Time Complexity:O(N)
        //Auxiliary space:O(N)
    }
}
