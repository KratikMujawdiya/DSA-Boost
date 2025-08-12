package Searching;

public class Q14 {
    public static int peakIndexInMountainArray(int[] arr) {

        //------------------>Brute force approach

        /* int ans=arr[0];
        int ans2=0;
        for(int i=0; i<arr.length; i++){
            if(ans<arr[i]){
                ans=arr[i];
                ans2=i;
            }
        }
        return ans2;*/

        //Time Complexity:O(N)
        //Space Complexity:O(1)

        //------------------->Optimized approach

        int s=0;
        int e=arr.length;
        //peak element=arr[i-1]<arr[i]>arr[i+1];
        while(s<e){
            int mid=s+(e-s)/2;
            if((mid+1)<arr.length && arr[mid]<arr[mid+1]){
                s=mid+1;
            }else{
                e=mid;
            }
        }
        return s;

        //Time Complexity:O(logN)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        int nums[]={0,10,5,2};
        int peakIndex=peakIndexInMountainArray(nums);
        System.out.println(peakIndex);
    }
}
