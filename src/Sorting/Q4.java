package Sorting;

import java.util.Arrays;

public class Q4 {
    public static int[] countingSort(int arr[]){
        int largest=arr[0];
        for(int i=0; i<arr.length; i++){
            largest=Math.max(largest,arr[i]);
        }
        int count[]=new int[largest+1];
        for(int i=0; i<arr.length; i++){
            count[arr[i]]++;
        }
        int j=0;
        //let K=largest so outer loop run from 0 to K and inner run till n times in worst case
        //so time complexity will be = O(N+K)
        for (int i=0; i<count.length; i++){
            while (count[i]>0){
                arr[j]=i;
                j++;
                count[i]--;
            }
        }
        return arr;
        //Time Complexity:O(N+K)
        //Space Complexity:O(N+1)
    }
    public static void main(String[] args) {
        int arr[]={1,4,1,3,2,4,3,7};
        int ans[]=countingSort(arr);
        System.out.println(Arrays.toString(ans));
    }
}
