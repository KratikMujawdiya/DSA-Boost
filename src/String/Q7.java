package String;

public class Q7 {
    public static boolean rotateString(String s, String goal) {

        //----------------->Optimized approach

        if(s.length()!=goal.length()){
            return false;
        }
        String combined=s+s;
        return combined.contains(goal);

        //Time Complexity:O(N)
        //Space Complexity:O(N)

        //----------------->Brute force approach approach

        /* int k=s.length();
        StringBuilder sb=new StringBuilder(s);
        while(k>0){
            sb.append(sb.charAt(0));
            sb.deleteCharAt(0);
            if(sb.toString().equals(goal)){
                return true;
            }
            k--;
        }
        return false;*/

        //Time Complexity:O(N2)->O(N)->while+O(N)->deleteCharAt()+O(N)->equals()
        //Space Complexity:O(N)
    }
    public static void main(String[] args) {
        String s = "abcde", goal = "cdeab";
        boolean ans=rotateString(s,goal);
        System.out.println(ans);
    }
}
