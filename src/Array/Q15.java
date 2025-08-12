package Array;

public class Q15 {
    public static int findMissing(int nums[]){

        //----------------->Brute force approach

        /* int count=0;
        for(int i=0; i<=nums.length; i++){
            count=0;
            for(int j=0; j<nums.length; j++){
                if(i==nums[j]){
                    count++;
                }
            }
            if(count==0){
                return i;
            }
        }
        return -1;*/

        //Time Complexity=O(n2)
        //Space Complexity=O(1)

        //----------------->Better approach

        /* int freq[]=new int[nums.length+1];
        for(int i=0; i<nums.length; i++){
            freq[nums[i]]++;
        }
        for(int i=0; i<freq.length; i++){
            if(freq[i]==0){
                return i;
            }
        }
        return -1;*/

        /* Time Complexity: O(N) + O(N) ~ O(2*N),  where N = size of the array+1.
           Reason: For storing the frequencies in the hash array, the program takes O(N)
           time complexity and for checking the frequencies in the second step again O(N)
           is required. So, the total time complexity is O(N) + O(N).

          Space Complexity: O(N), where N = size of the array+1. Here we are using an extra
          hash array of size N+1.
         */

        //----------------->Optimized approach

        int n=nums.length;
        int actualSum=n*(n+1)/2;
        int realSum=0;
        for(int i=0; i<nums.length; i++){
            realSum=realSum+nums[i];
        }
        int missingNumber=actualSum-realSum;
        return missingNumber;

        /* Time Complexity: O(N), where N = size of array+1.
        Reason: Here, we need only 1 loop to get the sum of the array elements.
        The loop runs for approx. N times. So, the time complexity is O(N).

        Space Complexity: O(1) as we are not using any extra space.*/
    }
    public static void main(String[] args) {
        int nums[] = {9,6,4,2,3,5,7,0,1};
         int ans=findMissing(nums);
        System.out.println(ans);
    }
}
