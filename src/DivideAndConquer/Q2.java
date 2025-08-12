package DivideAndConquer;

import java.util.Arrays;

public class Q2 {
    public static int partition(int arr[],int si,int ei){
        //step-1:select pivot element
        int pivot=arr[ei];
        //step-2:set ith pointer
        int i=si-1;
        //step-3:traverse on for loop and and get elements which are less than pivot
        for (int j=si; j<ei; j++){
            if(arr[j]<=pivot) {
                i++;
                //swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        i++;
        int temp=arr[ei];
        arr[ei]=arr[i];
        arr[i]=temp;
        //step-4:Return pivot index
        return i;
    }
    public static void quickSort(int arr[],int si,int ei){
        //Base Case
        if(si>=ei){
            return;
        }
        //Work:find pivot index
        int pIdx=partition(arr,si,ei);
        //Recursive call
        quickSort(arr,si,pIdx-1);
        quickSort(arr,pIdx+1,ei);
    }
    public static void main(String[] args) {
         int arr[]={6,3,10,1,5,9,10,10,12};
         quickSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
}
