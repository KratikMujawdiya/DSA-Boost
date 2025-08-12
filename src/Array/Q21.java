package Array;

import java.util.Arrays;
import java.util.HashMap;

public class Q21 {
    public static int[] twoSum(int nums[],int target){
        //--------------->Brute force approach
        /* int ans[]=new int[2];
        for(int i=0; i<nums.length; i++){
            for(int j=i+1; j<nums.length; j++){
                if(nums[i]+nums[j]==target){
                    ans[0]=i;
                    ans[1]=j;
                }
            }
        }
        return ans; */
        //Time Complexity:O(n2)
        //Space Complexity:O(1)

        //-------------->Optimized approach

        int ans[]=new int[2];
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int diff=target-nums[i];
            if(map.containsKey(diff)){
               ans[0]=map.get(diff);
               ans[1]=i;
            }
            map.put(nums[i],i);
        }
        return ans;
        //Time Complexity:O(n)
        //Space Complexity:O(n)
    }
    public static void main(String[] args) {
        int arr[]={2,7,11,15};//{3,3};
        int target=9;//6;
        int ans[]=twoSum(arr,target);
        System.out.println(Arrays.toString(ans));
    }
}
