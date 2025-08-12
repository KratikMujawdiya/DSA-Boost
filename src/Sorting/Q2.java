package Sorting;

import java.util.Arrays;

public class Q2 {
    public static int[] selectionSort(int arr[]){
        int n=arr.length;
        for(int i=0; i<n-1; i++){
            int minIndex=i;
            for(int j=i+1; j<n; j++){
                if(arr[minIndex]>arr[j]){
                    minIndex=j;
                }
            }
            //swap
            int temp=arr[minIndex];
            arr[minIndex]=arr[i];
            arr[i]=temp;
        }
        return arr;
    }
    public static void main(String[] args) {
        int arr[]={4,1,3,9,7};//{5,4,1,3,2};
        int ans[]=selectionSort(arr);
        //Time Complexity:O(N2) in all cases
        //Space Complexity=O(1)
        System.out.println(Arrays.toString(ans));
    }
}
