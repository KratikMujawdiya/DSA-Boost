package Array;

public class Q18 {
    public static int singleNumber(int[] nums) {

        //------------>Brute force approach

        for(int i=0; i<nums.length; i++){
            int count=0;
            for(int j=0; j<nums.length; j++){
                if(nums[i]==nums[j]){
                    count++;
                }
            }
            if(count==1){
                return nums[i];
            }
        }
        return -1;

        /* Time Complexity: O(N2), where N = size of the given array.
        Reason: For every element, we are performing a linear search to count its
        occurrence. The linear search takes O(N) time complexity. And there are N elements
        in the array. So, the total time complexity will be O(N2).
        Space Complexity: O(1) as we are not using any extra space.*/

        //------------>Optimized approach
        /* int ans=0;
        for(int i:nums){
            ans=ans^i;
        }
        return ans;*/
        //Time Complexity:O(n)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        int arr[]={4,1,2,1,2};
        int ans=singleNumber(arr);
        System.out.println(ans);
    }
}
