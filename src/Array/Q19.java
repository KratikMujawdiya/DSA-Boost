package Array;

public class Q19 {
    public static int longestSubArray(int arr[],int k){
        //--------------->Brute force approach

        /* int maxLength=0;
        for(int i=0; i<arr.length; i++){
            for(int j=i; j<arr.length; j++){
                long sum=0;
                int length=0;
                for(int x=i; x<=j; x++){
                    sum=sum+arr[x];
                    length++;
                }
                if(sum==k){
                    maxLength=Math.max(maxLength,length);
                }
            }
        }
        return maxLength; */

        //Time complexity:O(n3)
        //Reason: We are using three nested loops, each running approximately N times.
        //Space Complexity:O(1)

        //--------------->Optimized approach

        /* prefixArr is an array in which each element is the sum of all previous elements which
           appeared before and itself.
         */

        //--------------->Brute force approach

        int maxLength=0;
        for(int i=0; i<arr.length; i++){
            long sum=0;
            for(int j=i; j<arr.length; j++){
                sum=sum+arr[j];
                if(sum==k){
                    maxLength=Math.max(maxLength,j-i+1);
                }
            }
        }
        return maxLength;

        //Time complexity:O(n2)
        //Reason: We are using three nested loops, each running approximately N times.
        //Space Complexity:O(1)

    }
    public static void main(String[] args) {
        //N = 5, k = 10, array[] = {2,3,5,1,9}
        int arr[]={2,3,5,1,9};
        int k=10;
        int ans=longestSubArray(arr,k);
        System.out.println(ans);
    }
}
