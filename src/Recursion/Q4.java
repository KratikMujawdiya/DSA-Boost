package Recursion;

public class Q4 {
    public static int printSum(int n){
        //Base Case
        if(n==1){
            return n;
        }
        //Work+Recursive call
        int sum=n+printSum(n-1);

        return sum;
    }
    public static void main(String[] args) {
        int n=10;
        int ans=printSum(n);
        System.out.println(ans);
    }
}
