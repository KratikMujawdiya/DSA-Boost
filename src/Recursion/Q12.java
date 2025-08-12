package Recursion;

public class Q12 {
    public static int calcPow(int n,int pow){
        //Base Case
        if(pow==0){
            return 1;
        }
        //Work+Recursive call
        int ans=n*calcPow(n,pow-1);

        return ans;
    }
    public static void main(String[] args) {
        int n=2,pow=5;
        int ans=calcPow(n,pow);
        System.out.println(ans);
    }
}
