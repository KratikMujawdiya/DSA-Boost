package Searching;

public class Q7 {
    public static int searchInRotatedSortedArr(int nums[],int target){

        //------------->Brute force approach

        /* for(int i=0; i<nums.length; i++){
            if(nums[i]==target){
                return i;
            }
        }
        return -1;*/
        //Time Complexity:O(N)
        //Space Complexity:O(1)

        //------------>Optimized approach

        int start=0;
        int end=nums.length-1;
        while (start<=end){
            int mid=start+(end-start)/2;
            if(nums[mid]==target){
                return mid;
            }
            //left part sorted
            if(nums[start]<=nums[mid]){
                if(target>=nums[start] && target<=nums[mid]){
                    end=mid-1;
                }else{
                    start=mid+1;
                }
            }else{//right part sorted
                if(target>=nums[mid] && target<=nums[nums.length-1]){
                    start=mid+1;
                }else{
                    end=mid-1;
                }
            }
        }
        return -1;
        //Time complexity:O(logN)
        //Space complexity:O(1)
    }
    public static void main(String[] args) {
        int nums[] = {4,5,6,7,0,1,2}, target = 0;
        int ans=searchInRotatedSortedArr(nums,target);
        System.out.println(ans);
    }
}
