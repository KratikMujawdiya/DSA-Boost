package Searching;

public class Q11 {
    public static int searchTarget(int nums[],int target){

        //---------->Brute force approach

        /* for(int i=0; i<nums.length; i++){
            if(nums[i]==target){
                return i;
            }
        }
        return -1;*/

        //Time Complexity:O(N)
        //Space Complexity:O(1)

        //----------->Optimized approach

        int start=0;
        int end=nums.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;

            if(nums[mid]==target){
                return mid;
            }
            if ((mid-1)>=0 && nums[mid-1]==target) {
                return mid-1;
            }
            if ((mid+1)<nums.length && nums[mid+1]==target) {
                return mid+1;
            }

            if(nums[mid]>target){
                //left search
                end=mid-2;
            }else{
                //right search
                start=mid+2;
            }
        }
        return -1;

        //Time Complexity:O(logN)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        int arr[]={10,3,40,20,50,80,70};
        int target=40;
        int ans=searchTarget(arr,target);
        System.out.println("Target found at index:"+ans);
    }
}
