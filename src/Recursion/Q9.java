package Recursion;

import java.util.Arrays;

public class Q9 {
    public static int[] reverseArr(int arr[],int l,int r){
        //Base Case
        if(l>r){
            return arr;
        }
       //Work
        int temp=arr[l];
        arr[l]=arr[r];
        arr[r]=temp;
        //Recursive call
        return reverseArr(arr,l+1,r-1);
    }
    public static void main(String[] args) {
       int arr[]={1,2,3,4,5};
       int l=0;
       int r=arr.length-1;
       int ans[]=reverseArr(arr,l,r);
        System.out.println(Arrays.toString(ans));
    }
}
