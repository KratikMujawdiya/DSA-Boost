package Stack;
import java.util.Stack;
public class Q7 {
    public static boolean isValid(String str){
       Stack<Character>s=new Stack<>();
       for(int i=0; i<str.length(); i++){
           char ch=str.charAt(i);
           if(ch=='('||ch=='{'||ch=='['){
             s.push(ch);
           }else{
               if(s.isEmpty()){ //")}])"
                   return false;
               }
               if(s.peek()=='(' && ch==')'||
                       s.peek()=='{' && ch=='}'||
                       s.peek()=='[' && ch==']'){
                  s.pop();
               }else{
                   return false;
               }
           }
       }
       if(s.isEmpty()){
           return true;
       }
       return false;
    }
    public static void main(String args[]){
        String s="({[]}())";
        boolean ans=isValid(s);
        if(ans){
            System.out.println("Valid Parenthesis");
        }else{
            System.out.println("Not Valid Parenthesis");
        }
    }
}
