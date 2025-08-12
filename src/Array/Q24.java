package Array;

public class Q24 {
    public static int maxSubArray(int[] nums) {

       //------------------>Brute force approach

        /* int n=nums.length;
        int currSum,maxSum=0;
        for(int i=0; i<n; i++){
            int start=i;
            for(int j=i; j<n; j++){
                int end=j;
                currSum=0;
                for(int k=start; k<=end; k++){
                   currSum=currSum+nums[k];
                }
                maxSum=Math.max(currSum,maxSum);
            }
        }
        return maxSum;*/

        //Time Complexity:O(N3)
        //Space Complexity:O(1)

        //-----------------> Better approach

        /* int n=nums.length;
        int currSum,maxSum=0;
        for(int i=0; i<n; i++){
            currSum=0;
            for(int j=i; j<n; j++){
                currSum=currSum+nums[j];
                maxSum=Math.max(maxSum,currSum);
            }
        }
        return maxSum; */

        //Time Complexity:O(N2)
        //Space Complexity:O(1)

        //-----------------> Optimized approach(Kadane's Algorithm)

        //Kadane's algorithm apply when negative elements are present in an array

        int ms=Integer.MIN_VALUE;
        int cs=0;
        for(int i=0; i<nums.length; i++){
            cs=cs+nums[i];
            ms=Math.max(cs,ms);
            if(cs<0){
                cs=0;
            }
        }
        return ms;

        //Time Complexity:O(N)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        int arr[]={-2,1,-3,4,-1,2,1,-5,4};
        int ans=maxSubArray(arr);
        System.out.println(ans);
    }
}
