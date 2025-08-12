package Searching;

public class Q8 {
    public static boolean searchInRotatedSortedArr(int nums[],int target){

        //------------>Brute force approach

        /* for(int i=0; i<nums.length; i++){
            if(nums[i]==target){
                return true;
            }
        }
        return false;*/

        //Time Complexity:O(N)
        //Space Complexity:O(1)

        //------------>Optimized approach

        int s=0;
        int e=nums.length-1;

        while(s<=e){
            int mid=s+(e-s)/2;
            if(nums[mid]==target){
                return true;
            }
            //Shrink search space if nums[start]=nums[mid]=nums[end]
            //Edge Case
            if(nums[s]==nums[mid] && nums[mid]==nums[e]){
                s=s+1;
                e=e-1;
                continue;
            }
            //left sorted
            if(nums[s]<=nums[mid]){
                if(nums[s]<=target && target<=nums[mid]){
                    e=mid-1;
                }else{
                    s=mid+1;
                }
            }else{//right sorted
                if(nums[mid]<=target && target<=nums[nums.length-1]){
                    s=mid+1;
                }else{
                    e=mid-1;
                }
            }
        }
        return false;
        //Time Complexity:O(logN)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        int arr[]={2,5,6,0,0,1,2}, target=0;
        boolean ans=searchInRotatedSortedArr(arr,target);
        System.out.println(ans);
    }
}
