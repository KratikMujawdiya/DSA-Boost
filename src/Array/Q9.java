package Array;

import java.util.Arrays;

public class Q9 {
    public static int[] rightRotate(int arr[]){

        //-------------->Brute force approach

        /* int temp[]=new int[arr.length];
        for(int i=0; i<arr.length-1; i++){
            temp[i+1]=arr[i];
        }
        temp[0]=arr[arr.length-1];
        return temp;*/

        //Time Complexity=O(n)
        //Space Complexity=O(n)

        //-------------->Optimize approach

        int n=arr.length;
        int temp=arr[n-1];
        for(int i=arr.length-1; i>0; i--){
            arr[i]=arr[i-1];
        }
        arr[0]=temp;
        return arr;

        //Time Complexity=O(n)
        //Space Complexity=O(1)
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7};
        int ans[]=rightRotate(arr);
        System.out.println(Arrays.toString(ans));
    }
}
