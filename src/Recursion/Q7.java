package Recursion;

public class Q7 {
    public static int feb(int n){
        //Base Case
        if(n==0||n==1){
            return n;
        }
        //Work+Recursive call
        int ans=feb(n-1)+feb(n-2);

        return ans;
    }
    public static void main(String[] args) {
        int n=7;
        int ans=feb(n);
        System.out.println(ans);
    }
}
