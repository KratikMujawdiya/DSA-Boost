package Array;

import java.util.Arrays;

public class Q7 {
    public static int[] leftRotate(int arr[]){
        //---------------->Brute force approach

        /* int temp[]=new int[arr.length];
        for(int i=1; i<arr.length; i++){
            temp[i-1]=arr[i];
        }
        temp[arr.length-1]=arr[0];
        return temp; */

        //Time Complexity:O(N)
        //Space Complexity:O(N)

        //--------------->Optimized approach

        int temp=arr[0];
        for(int i=0; i<arr.length-1; i++){
            arr[i]=arr[i+1];
        }
        arr[arr.length-1]=temp;
        return arr;
        //Time Complexity: O(n), as we iterate through the array only once.
        // Space Complexity: O(1) as no extra space is used
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int ans[]=leftRotate(arr);
        System.out.println(Arrays.toString(ans));
    }
}
