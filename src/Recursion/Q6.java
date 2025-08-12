package Recursion;

public class Q6 {
    public static int fact(int n){
        //Base Case
        if(n==0){
            return 1;
        }
        //Work+Recursive call
        int ans=n*fact(n-1);

        return ans;
    }
    public static void main(String[] args) {
        int n=7;
        int ans=fact(n);
        System.out.println(ans);
    }
}
