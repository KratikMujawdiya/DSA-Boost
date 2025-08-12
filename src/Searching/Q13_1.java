package Searching;

public class Q13_1 {
    public static int findSqrt(int n){
        int s=0;
        int e=n;
        int ans=0;
        while(s<=e){
            int mid=s+(e-s)/2;
            long value=(long)mid*mid;
            if(value<=n){
                ans=mid;
                //search right
                s=mid+1;
            }else{
                //search left
                e=mid-1;
            }
        }
        return ans;

        //Time Complexity:O(logN)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        int n=40;
        int ans=findSqrt(n);

        double finalAns=ans;
        double step=0.1;
        int precision=4;

        for(int i=0; i<precision; i++){
            for(double j=finalAns; j*j<=n; j=j+step){
                finalAns=j;
            }
            step=step/10;
        }

        System.out.println(finalAns);
    }
}
