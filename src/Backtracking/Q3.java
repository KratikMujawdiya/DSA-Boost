package Backtracking;

public class Q3 {
    public static void findAllPermutation(String s,String ans){
        //Base Case
        if(s.length()==0){
            System.out.println(ans);
            return;
        }
        for(int i=0; i<s.length(); i++){
            char curr=s.charAt(i);
            //abcde = ab+de->remove c
            String newStr=s.substring(0,i)+s.substring(i+1);//O(N)
            //Recursive call
            findAllPermutation(newStr,ans+curr);//O(N)
        }
        //Time Complexity:O(N*!N)
        //Space Complexity:O(N)
    }
    public static void main(String[] args) {
       String s="abc";
       String ans="";
       findAllPermutation(s,ans);
    }
}
