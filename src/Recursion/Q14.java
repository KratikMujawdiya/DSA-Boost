package Recursion;

public class Q14 {
    public static boolean isPowOfFour(int n){
        if(n==1){
            return true;
        }else if(n<1||n%4!=0){
            return false;
        }
        return isPowOfFour(n/4);
    }
    public static void main(String[] args) {
       int n=32;
       boolean ans=isPowOfFour(n);
        System.out.println(ans);
    }
}
