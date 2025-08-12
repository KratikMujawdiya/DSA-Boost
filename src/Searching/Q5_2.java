package Searching;

import java.util.Arrays;

public class Q5_2 {
    public static int firstPos(int nums[],int target){
        int s=0;
        int e=nums.length-1;
        int pos=-1;
        while(s<=e){
            int mid=s+(e-s)/2;
            if(nums[mid]==target){
                pos=mid;
                //look for smallest index or first position
                e=mid-1;
            }else if(nums[mid]>target){
                //search in left
                e=mid-1;
            }else{
                //search in right
                s=mid+1;
            }
        }
        return pos;
    }
    public static int lastPos(int nums[],int target){
        int s=0;
        int e=nums.length-1;
        int pos=-1;
        while(s<=e){
            int mid=s+(e-s)/2;
            if(nums[mid]==target){
                pos=mid;
                //look for largest index or last position
                s=mid+1;;
            }else if(nums[mid]>target){
                //search in left
                e=mid-1;
            }else{
                //search in right
                s=mid+1;
            }
        }
        return pos;
    }
    public static int[] searchRange(int[] nums, int target) {
        int ans[]={-1,-1};//if ans not found then return it
        ans[0]=firstPos(nums,target);
        ans[1]=lastPos(nums,target);
        //Time complexity:O(logN)
        //space complexity:O(2)
        return ans;
    }
    public static void main(String[] args) {
        int nums[] = {5,7,7,8,8,10}, target = 8;//[3,4]
        int ans[]=searchRange(nums,target);
        System.out.println(Arrays.toString(ans));
    }
}
