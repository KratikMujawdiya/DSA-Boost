package Searching;

public class Q2 {
    public static int binarySearch(int arr[],int target){
        int start=0;
        int end=arr.length-1;
        while (start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]==target){
                return mid;
            }else if(arr[mid]>target){
                //search in left
                end=mid-1;
            }else{
                //search in right
                start=mid+1;
            }
        }
        return -1;
        //Time complexity=O(logN)
        //Space complexity=O(1)
    }
    public static void main(String args[]){
        int arr[]={-1,0,3,5,9,12};
        int target=9;
        int ans=binarySearch(arr,target);
        System.out.println("Element found at index:"+ans);
    }
}
