package Searching;

public class Q9 {
    public static int findMinInRotatedSortedArr(int nums[]){

        //-------------->Brute force approach

        /* int min=Integer.MAX_VALUE;
        for(int i=0; i<nums.length; i++){
            min=Math.min(min,nums[i]);
        }
        return min;*/

        //Time Complexity:O(N)
        //Space Complexity:O(1)

        //----------->Optimized approach
        //if left sorted then definately arr[s] sabse chhota element hoga

        int s=0;
        int e=nums.length-1;
        int min=Integer.MAX_VALUE;
        while(s<=e) {
            int mid = s + (e - s) / 2;
            if(nums[s]<=nums[mid]){
                min=Math.min(min,nums[s]);
                s=mid+1;
            }else{
                min=Math.min(min,nums[mid]);
                e=mid-1;
            }
        }
        return min;

        //Time Complexity:O(logN)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        int nums[] = {4,5,6,7,0,1,2};
        int ans=findMinInRotatedSortedArr(nums);
        System.out.println(ans);
    }
}
