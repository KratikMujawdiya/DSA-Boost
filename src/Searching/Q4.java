package Searching;

public class Q4 {
    public static int upperBound(int arr[],int target){

        //------------------>Brute force approach

        /* for(int i=0; i<arr.length; i++){
            if(arr[i]>target){
               return i;
            }
        }
        return arr.length;*/

        //Time Complexity:O(N)
        //Space Complexity:O(1)

        //---------------->Optimized approach

        int start=0;
        int end=arr.length-1;
        int index=arr.length;
        while (start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]>target){
               index=mid;
               //look for smallest index
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        return index;

        //Time Complexity:O(logN)
        //Space Complexity:O(1)
    }
    public static void main(String args[]){
        int arr[]={2,5,6,6,7,10,11,12};
        int target=12;
        int upperBound=upperBound(arr,target);
        System.out.println("Upperbound is:"+upperBound);
    }
}
