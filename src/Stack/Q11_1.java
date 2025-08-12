package Stack;

import java.util.Arrays;

public class Q11_1 {
    public static int[] nextGreaterElements(int nums[]){
        int nge[]=new int[nums.length];
        int n=nums.length;
        Arrays.fill(nge,-1);
        for(int i=0; i<2*nums.length; i++){
            for(int j=i+1; j<i+n; j++){
               if(nums[j%n]>nums[i%n]){
                   nge[i%n]=nums[j%n];
                   break;
               }
            }
        }
        return nge;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,3};//[2, 3, 4, -1, 4]
        int ans[]=nextGreaterElements(arr);
        System.out.println(Arrays.toString(ans));
    }
}
