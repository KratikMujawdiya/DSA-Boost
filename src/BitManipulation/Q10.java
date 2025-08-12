package BitManipulation;

public class Q10 {
    public static boolean isPowerOfTwo(int n) {
        if(n<=0) return false; // Covering all test cases of negative and zero
        return ((n&(n-1))==0); // Bit  wise operation
    }
    public static void main(String[] args) {
        int n=16;
        boolean ans=isPowerOfTwo(n);
        System.out.println(ans);
    }
}
