package Array;

import java.util.Arrays;

public class Q5 {
    public static int findSmall(int arr[]){

        //------------>Brute force approach

        /* Arrays.sort(arr);
        return arr[0]; */

        //Time Complexity: O(N*log(N))
        //Space Complexity: O(1)

        //----------->Optimized approach

        int small=arr[0];
        for(int i=0; i<arr.length; i++){
            if(small>arr[i]){
                small=arr[i];
            }
        }
        return small;

        //Time Complexity: O(N)
        //Space Complexity: O(1)
    }
    public static void main(String[] args) {
        int[] arr = {2,2,69,77,145,20};
        int ans=findSmall(arr);
        System.out.println("Smallest element in a given array is:"+ans);
    }
}
