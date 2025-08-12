package Array;

import java.util.Arrays;

public class Q22 {
    public static int[] sortColors(int nums[]){

        //-------------->Brute force approach

        /* int n=nums.length;
        for(int i=1; i<n; i++){
            for(int j=0; j<n-i; j++){
                if(nums[j]>nums[j+1]){
                    int temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                }
            }
        }
        return nums; */

        //Time Complexity:O(n2)
        //Space Complexity:O(1)

        //-------------->Optimized approach

        int cnt0=0,cnt1=0,cnt2=0;
        for(int i=0; i<nums.length; i++){
            if(nums[i]==0) cnt0++;
            if(nums[i]==1) cnt1++;
            if(nums[i]==2) cnt2++;
        }
        for(int i=0; i<cnt0; i++)
            nums[i]=0;
        for(int i=cnt0; i<cnt0+cnt1; i++)
            nums[i]=1;
        for(int i=cnt0+cnt1; i< nums.length; i++)
            nums[i]=2;

        return nums;

        //Time Complexity:O(n)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        int arr[]={2,0,2,1,1,0};
        int ans[]=sortColors(arr);
        System.out.println(Arrays.toString(ans));
    }
}
