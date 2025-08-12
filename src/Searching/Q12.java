package Searching;

public class Q12 {
    public static int findPeakIndex(int nums[]){

        //------------Brute force approach

        /* if(nums.length==1){
            return 0;
        }
        if(nums[0]>nums[1]){
            return 0;
        }
        if(nums[nums.length-1]>nums[nums.length-2]){
            return nums.length-1;
        }
        for(int i=1; i<nums.length-1; i++){
            if(nums[i]>nums[i-1] && nums[i]>nums[i+1]){
                return i;
            }
        }
        return 0; */

        //Time Complexity:O(N)
        //Space Complexity:O(1)

        //------------>Optimized approach

        if(nums.length==1){
            return 0;
        }
        if(nums[0]>nums[1]){
            return 0;
        }
        if(nums[nums.length-1]>nums[nums.length-2]){
            return nums.length-1;
        }
        int s=1;
        int e=nums.length-2;
        while(s<=e){
            int mid=s+(e-s)/2;
            if(nums[mid]>nums[mid-1] && nums[mid]>nums[mid+1]){
                return mid;
            }
            if(nums[mid]>nums[mid-1]){
                s=mid+1;
            }else{
                e=mid-1;
            }
        }
        return -1;

        //Time Complexity:O(logN)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        int nums[]={1,2,1,3,5,6,4};
        int ans=findPeakIndex(nums);
        System.out.println(ans);
    }
}
