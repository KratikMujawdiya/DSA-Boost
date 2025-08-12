package DivideAndConquer;

import java.util.Arrays;

public class Q1 {
    public static void merge(int arr[],int si,int mid,int ei){
        int temp[]=new int[ei-si+1];
        int i=si;
        int j=mid+1;
        int k=0;
        while (i<=mid && j<=ei){
            if(arr[i]<arr[j]){
                temp[k]=arr[i];
                i++;
            }else {
                temp[k]=arr[j];
                j++;
            }
            k++;
        }
        //leftover element of left part
        while(i<=mid){
            temp[k++]=arr[i++];
        }
        //leftover element of right part
        while(j<=ei){
            temp[k++]=arr[j++];
        }
        //put element in sorted order in given array
        for(k=0,i=si; k<temp.length; k++,i++){
            arr[i]=temp[k];
        }
    }
    public static void mergeSort(int arr[],int si,int ei){
        //Base Case
        if(si>=ei){
            return;
        }
        int mid=si+(ei-si)/2;
        //Divide approach
        mergeSort(arr,si,mid);//left part
        mergeSort(arr,mid+1,ei);//right part
        //Conquer approach
        merge(arr,si,mid,ei);
    }
    public static void main(String[] args) {
        int arr[]={8,1,20,30,6,5,60,5};
        System.out.println(Arrays.toString(arr));
        mergeSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
}
