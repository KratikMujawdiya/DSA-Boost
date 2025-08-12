package Array;

import java.util.Arrays;

public class Q10 {
    public static int[] rightRotate(int arr[],int k){
        //-------------->Brute force approach

        /* int n=arr.length;
        k=k%n;
        while (k>0){
            int temp=arr[arr.length-1];
            for(int i=arr.length-1; i>0; i--){
                arr[i]=arr[i-1];
            }
            arr[0]=temp;
            k--;
        }
        return arr; */

        //Time Complexity=k*(n-1)=O(k*n)
        //Space Complexity=k*(n-1)=O(1)

        //----------------->Optimized approach

        int n=arr.length;

        if(k>n)
         k=k%n;

        reverse(arr,0,n-1);
        reverse(arr,0,k-1);
        reverse(arr,k,n-1);

        return arr;

        //Time Complexity:O(n)
        //Space Complexity:O(1)
    }
    public static void reverse(int arr[],int l,int r){
        while (l<r){
            int temp=arr[l];
            arr[l]=arr[r];
            arr[r]=temp;
            l++;
            r--;
        }
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7};
        int k=3;
        int ans[]=rightRotate(arr,k);
        System.out.println(Arrays.toString(ans));
    }
}
