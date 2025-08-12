package String;
import java.util.HashMap;
public class Q10 {
    public static boolean isIsomorphic(String s, String t) {
        HashMap<Character,Character>map1=new HashMap<>();
        HashMap<Character,Boolean>map2=new HashMap<>();

        for(int i=0; i<s.length(); i++){
            char ch1=s.charAt(i);
            char ch2=t.charAt(i);
            if(map1.containsKey(ch1)){
                if(map1.get(ch1)!=ch2){
                    return false;
                }
            }else{
                if(map2.containsKey(ch2)){
                    return false;
                }else{
                    map1.put(ch1,ch2);
                    map2.put(ch2,true);
                }
            }
        }
        return true;
        //https://youtu.be/6Qkail843d8?si=14phsrMMTuwoLT9k
    }
    public static void main(String[] args) {
        String s="abcd",t="xxyz";//s="paper" t="title"->true
        boolean ans=isIsomorphic(s,t);
        if(ans){
            System.out.println("Isomorphic strings");
        }else{
            System.out.println("Not Isomorphic strings");
        }
    }
}
