package Array;

import java.util.Arrays;

public class Q29_1 {
    public static int trap(int height[]){
        int n=height.length;
        int leftMax[]=new int[n];
        leftMax[0]=height[0];
        for(int i=n-1; i>0; i--){
            int leftMaxi=height[i];
            for(int j=i; j>=0; j--){
                if(height[j]>leftMaxi){
                    leftMaxi=height[j];
                }
            }
            leftMax[i]=leftMaxi;
        }
        System.out.println(Arrays.toString(leftMax));
        int rightMax[]=new int[n];
        rightMax[n-1]=height[n-1];
        for(int i=0; i<n-1; i++){
            int rightMaxi=height[i];
            for(int j=i; j<n; j++){
                if(height[j]>rightMaxi){
                    rightMaxi=height[j];
                }
            }
            rightMax[i]=rightMaxi;
        }
        System.out.println(Arrays.toString(rightMax));
        int trappedWater=0;
        for(int i=0; i<height.length; i++){
            int waterStore=Math.min(leftMax[i],rightMax[i])-height[i];
            trappedWater=trappedWater+waterStore;
        }
        return trappedWater;
        //Time Complexity:O(N2)
        //Space Complexity:O(N)
    }
    public static void main(String[] args) {
        int arr[]={4,2,0,6,3,2,5};
      int totalTrappedWater=trap(arr);
      System.out.println(totalTrappedWater);
    }
}
