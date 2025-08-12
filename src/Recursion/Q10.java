package Recursion;

public class Q10 {
    public static int reverseNumber(int n,int rev_n){
        if(n==0){
            return rev_n;
        }
       //Work
        rev_n=rev_n*10+n%10;
        //Recursive call
        return reverseNumber(n/10,rev_n);
    }
    public static void main(String[] args) {
        int n=12345;
        int rev_n=0;
        int ans=reverseNumber(n,rev_n);
        System.out.println(ans);
    }
}
