package Sorting;

import java.util.Arrays;

public class Q1 {
    public static int[] bubbleSort(int arr[]){
        int n=arr.length;
        boolean flag=false;
        for(int i=1; i<n; i++){
            for(int j=0; j<n-i; j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    flag=true;
                }
            }
            if(flag!=true){
                break;
            }
        }
        return arr;
    }
    public static void main(String[] args) {
       int arr[]= {10,9,8,7,6,5,4,3,2,1};//{4,1,3,3,7};
       int ans[]=bubbleSort(arr);
       //Time complexity:O(N2) in average case & worst case and O(N) in best case
        //O(N) when array is already sorted
        //Space Complexity=O(1)
       System.out.println(Arrays.toString(ans));
    }
}
