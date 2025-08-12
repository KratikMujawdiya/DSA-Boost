package Array;

import java.util.Arrays;

public class Q29_2 {
    public static int trap(int height[]){

        //-------------->Optimized approach

        int n=height.length;
        int leftMax[]=new int[n];
        //Step-1:calculate leftMax bar
        leftMax[0]=height[0];
        for(int i=1; i<n; i++){
            leftMax[i]=Math.max(height[i],leftMax[i-1]);
        }
        System.out.println(Arrays.toString(leftMax));
        //Step-1:calculate rightMax bar
        int rightMax[]=new int[n];
        rightMax[n-1]=height[n-1];
        for (int i=n-2; i>=0; i--){
            rightMax[i]=Math.max(height[i],rightMax[i+1]);
        }
        System.out.println(Arrays.toString(rightMax));
        int trappedWater=0;
        for(int i=0; i<height.length; i++){
           int waterStore=Math.min(leftMax[i],rightMax[i])-height[i];
           trappedWater=trappedWater+waterStore;
        }
        return trappedWater;
        //Time Complexity:O(3*N)
        //Space Complexity:O(N)+O(N)
    }
    public static void main(String[] args) {
        int arr[]={4,2,0,6,3,2,5};
        int totalTrapWater=trap(arr);
        System.out.println(totalTrapWater);
    }
}
