package Array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Q23 {
    public static int majorityElement(int[] nums) {

      //------------------>Brute force approach

        /* int n=nums.length;
        for(int i=0; i<nums.length; i++){
            int count=0;
            for(int j=0; j<nums.length; j++){
                if(nums[i]==nums[j]){
                    count++;
                }
            }
            if(count>(n/2)){
                return nums[i];
            }
        }
        return -1;*/

        //Time Complexity:O(n2)
        //Space Complexity:O(1)

        //------------------>Better approach

        /* Arrays.sort(nums);
        return nums[nums.length/2];*/

        //Time Complexity:O(nlogn)
        //Space Complexity:O(1)

        //---------------->Better approach

        int n=nums.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0; i<nums.length; i++){
            /*
              int value=map.getOrDefault(nums[i],0);
              map.put(nums[i],value+1);
             */
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            //Time Complexity:  O(N*logN)
        }
        System.out.println(map);
        for (Map.Entry<Integer,Integer>mp:map.entrySet()){
            if(mp.getValue()>n/2){
                return mp.getKey();
            }
        }
        return -1;
        //Time Complexity=O(N*logN)+O(N)
        //Space Complexity=O(n)
    }
    public static void main(String[] args) {
        int arr[]={2,2,1,1,1,2,2};
        int ans=majorityElement(arr);
        System.out.println(ans);
    }
}
