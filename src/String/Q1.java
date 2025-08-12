package String;

public class Q1 {
    public static String reverseString(String s){

        //---------------->Brute force approach

        /*StringBuilder sb=new StringBuilder(s);
        return sb.reverse().toString();*/

        //Time Complexity:O(N) because toString()->O(N) and reverse()->O(N)
        //Space Complexity:O(N)

        //------------>Optimized approach

        StringBuilder sb=new StringBuilder(s);
        int l=0;
        int r=sb.length()-1;
        while(l<r){
            char temp=sb.charAt(l);
            sb.setCharAt(l,sb.charAt(r));
            sb.setCharAt(r,temp);
            l++;
            r--;
        }
        return sb.toString();

        //Time Complexity:O(N) because toString()->O(N)
        //Space Complexity:O(N)
    }
    public static void main(String[] args) {
        String s="abcdefg";
        String ans=reverseString(s);
        System.out.println(ans);
    }
}
