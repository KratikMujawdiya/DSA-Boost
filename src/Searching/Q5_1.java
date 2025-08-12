package Searching;

import java.util.Arrays;

public class Q5_1 {
    public static int firstPos(int nums[],int target){
        for(int i=0; i<nums.length; i++){
            if(nums[i]==target){
                return i;
            }
        }
        return -1;
    }
    public static int lastPos(int nums[],int target){
        for(int i=nums.length-1; i>=0; i--){
            if(nums[i]==target){
               return i;
            }
        }
        return -1;
    }
    public static int[] searchRange(int[] nums, int target) {
        int ans[]={-1,-1};//if ans not found then return it
        ans[0]=firstPos(nums,target);
        ans[1]=lastPos(nums,target);
        //Time complexity:O(N)
        //space complexity:O(2)
        return ans;
    }
    public static void main(String[] args) {
        int nums[] = {5,7,7,8,8,10}, target = 8;//[3,4]
        int ans[]=searchRange(nums,target);
        System.out.println(Arrays.toString(ans));
    }
}
