package Array;

import java.util.Arrays;

public class Q4 {
    public static int findSecondMax(int arr[]){

        //----------->Brute force approach(It works when duplicates are not present)

        //Array size>=2

        /* if(arr.length<2){
            return -1;
        }
        Arrays.sort(arr);
        return arr[arr.length-2];*/

        //Time Complexity: O(NlogN), For sorting the array
        //Space Complexity: O(1)

        //----------------->Brute force approach-2

        /* int large=Integer.MIN_VALUE,secondLarge=Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            large=Math.max(large,arr[i]);
        }
        for(int i=0; i<arr.length; i++){
            if(secondLarge<arr[i] && arr[i]!=large){
                secondLarge=arr[i];
            }
        }
        return secondLarge; */

        //Time Complexity: O(N), We do two linear traversals in our array
        //Space Complexity: O(1)

        //--------->Optimized approach

        int large=Integer.MIN_VALUE,secondLarge=Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>large){
                secondLarge=large;
                large=arr[i];
            }else if(arr[i]>secondLarge && arr[i]!=large){
                secondLarge=arr[i];
            }
        }
        return secondLarge;

        //Time Complexity: O(N), Single-pass solution
        //Space Complexity: O(1)
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 7, 7, 5};
        int ans=findSecondMax(arr);
        System.out.println("Second largest element in a given array is:"+ans);
    }
}
