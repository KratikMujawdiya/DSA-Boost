package Searching;

public class Q13 {
    public static int findSqrt(int n){

        //------------>Brute force-1 approach

        /* int ans=0;
        for(int i=1; i<=n; i++){
            int sqrt=i*i;
            if(sqrt<=n){
               ans=i;
            }else{
                break;
            }
        }
        return ans; */

        //Time Complexity:O(logN)
        //Space Complexity:O(1)

        //------------>Brute force-2 approach

        /* return (int)Math.sqrt(n);*/

        //Time Complexity:O(N)
        //Space Complexity:O(1)

        //---------->Optimized approach

        int s=0;
        int e=n;
        int ans=0;
        while(s<=e){
            int mid=s+(e-s)/2;
            //s=2^31-1, e=2^32-1 and after s=2^32 in that case mid=2^32 which is out of int range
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
        int n=36;
        int ans=findSqrt(n);
        System.out.println(ans);
    }
}
