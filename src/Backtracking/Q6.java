package Backtracking;

public class Q6 {
    public static int gridWays(int i,int j,int n,int m){
        if(i==n||j==m){
            return 0;
        }
        if(i==n-1 && j==m-1){
            return 1;
        }
        int totalWays=gridWays(i,j+1,n,m)+gridWays(i+1,j,n,m);
        return totalWays;
    }
    public static void main(String[] args) {
        int n=3,m=3;
        int ans=gridWays(0,0,n,m);
        System.out.println(ans);
    }
}
