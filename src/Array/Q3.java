package Array;

import java.util.Arrays;

public class Q3 {
    public static int findMax(int arr[]){

        //----------------->Brute force approach(arr.length>=1)

        /* Arrays.sort(arr);
        return arr[arr.length-1];*/

        //Time Complexity: O(N*log(N))
        //Space Complexity: O(1)

        //----------------->Optimized approach

        int largest=arr[0];
        for(int i=0; i<arr.length; i++){
            if(largest<arr[i]){
                largest=arr[i];
             }
             //largest=Math.max(largest,arr[i]);
        }
        return largest;

        //Time Complexity: O(N)
        //Space Complexity: O(1)
    }
    public static void main(String[] args) {
        int arr[]={2,96,69,77,145,20};
        int ans=findMax(arr);
        System.out.println("Largest element in a given array is:"+ans);
    }
}
