package BitManipulation;

public class Q2 {
    public static int decToBin(int n){
        int bin=0,pow=0;
        while(n>0){
            int rem=n%2;
            bin=bin+rem*(int)Math.pow(10,pow);
            pow++;
            n=n/2;
        }
        return bin;
    }
    public static void main(String args[]){
        int n=10;
        int ans=decToBin(n);
        System.out.println(ans);
    }
}
