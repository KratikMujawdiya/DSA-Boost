package Array;

import java.util.Arrays;

public class Q2 {
    public static int[] reverseArray(int arr[]){

        //------------------>Brute force approach

        /* int n=arr.length;
        int new_arr[]=new int[n];
        for(int i=n-1; i>=0; i--){
            new_arr[n-i-1]=arr[i];
        }
        return new_arr;*/

        //Time Complexity: O(N)
        //Space Complexity: O(N)

        //------------------>Optimized approach

        int l=0,r=arr.length-1;
        while (l<r){
            int temp=arr[l];
            arr[l]=arr[r];
            arr[r]=temp;
            l++;
            r--;
        }
        return arr;
        //Time Complexity=O(N/2)=o(N) (because constant removed)
        //Space Complexity=O(1) (because only "temp" is used for it)
    }
    public static void main(String[] args) {
        int arr[]={4,8,9,11,13,30};
        int ans[]=reverseArray(arr);
        System.out.println(Arrays.toString(ans));
    }
}
