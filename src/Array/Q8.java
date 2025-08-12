package Array;

import java.util.Arrays;

public class Q8 {
    public static int[] leftRotate(int arr[],int k){

        //--------------->Brute force

           /* int n=arr.length
           k=k%n;
           if(n==0||k>n){
               return arr;
           }
           while (k>0) {
            int temp = arr[0];
            for (int i = 0; i < arr.length - 1; i++) {
                arr[i] = arr[i + 1];
            }
            arr[arr.length - 1] = temp;
            k--;
        }
        return arr; */

        //Time Complexity: O(n), as we iterate through the array only once.
        // Space Complexity: O(1) as no extra space is used

        //-------------->Optimized approach

        int n=arr.length;

        if(k>n)
         k=k%n;

        reverse(arr,0,n-1);
        reverse(arr,0,k);
        reverse(arr,k+1,n-1);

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
        int ans[]=leftRotate(arr,k);
        System.out.println(Arrays.toString(ans));
    }
}
