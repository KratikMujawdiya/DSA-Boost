package String;

public class Q2 {
    public static boolean isPalindrome(String s){

        //---------->Brute force approach

        /* StringBuilder sb=new StringBuilder(s);
        return sb.reverse().toString().equals(s);*/

        //Time Complexity:O(N) because toString()->O(N) and reverse()->O(N)
        //Space Complexity:O(N)

        //--------->Optimized approach

        int l=0;
        int r=s.length()-1;
        while (l<r){
           if(s.charAt(l)!=s.charAt(r)){
               return false;
           }
           l++;
           r--;
        }
        return true;

        //Time Complexity:O(N)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        String s="racecar";
        boolean ans=isPalindrome(s);
        System.out.println(ans);
    }
}
