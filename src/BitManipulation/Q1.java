package BitManipulation;

public class Q1 {
    public static int binToDec(int n){
        int dec=0,pow=0;
        while (n>0){
            int rem=n%10;
            dec=dec+rem*(int)Math.pow(2,pow);
            pow++;
            n=n/10;
        }
        return dec;
    }
    public static void main(String[] args) {
       int n=1011;
       int ans=binToDec(n);
       System.out.println(ans);
    }
}
