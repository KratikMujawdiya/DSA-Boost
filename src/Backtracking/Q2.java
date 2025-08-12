package Backtracking;

public class Q2 {
    public static void printAllSubsets(String s,int i,String ans){
        //Base Case
        if(i==s.length()){
            System.out.println(ans);
            return;
        }
        //Yes Choice
        printAllSubsets(s,i+1,ans+s.charAt(i));
        //No Choice
        printAllSubsets(s,i+1,ans);
    }
    public static void main(String[] args) {
        String s="abc";
        printAllSubsets(s,0,"");

        //Time Complexity:O(N*2^N)N because we are adding character in string
        //Space Complexity:O(N)=stack space
    }
}
