package Sorting;

import java.util.Arrays;

public class Q3 {
    public static int[] insertionSort(int arr[]){
        int n=arr.length;
        for(int i=1; i<n; i++){//terms=n-1
            int curr=arr[i];
            int j=i-1;
            while (j>=0 && arr[j]>curr){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=curr;
        }
        return arr;
        //Time Complexity:O(N2) in worst case and O(N) in best case
        //Best time complexity:When array is sorted or nearly sorted
        //Space Complexity=O(1)
    }
    public static void main(String[] args) {
        int arr[]={4,1,3,9,7};//{5,4,1,3,2};
        int ans[]=insertionSort(arr);
        System.out.println(Arrays.toString(ans));
    }
}
