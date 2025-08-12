package Searching;

public class Q3 {
    public static int lowerBound(int arr[],int target){

        //-------------------->Brute force approach

        /*
        for(int i=0; i<arr.length; i++){
            if(arr[i]>=target){
              return i;
            }
        }
        return arr.length; */

        //Time Complexity:o(N)
        //Space Complexity:O(1)

        //----------------->Optimized approach

        int start=0;
        int end=arr.length-1;
        int index=arr.length;
        while (start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]>=target){
                index=mid;
                //search for smallest index(lowerbond)
                end=mid-1;
            }else if(arr[mid]<target){
                start=mid+1;
            }
        }
        return index;

        //Time Complexity:O(logN)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        int arr[]={3,5,8,15,19,19,19};//{3,4,5,6,6,8} target=9, ans=6;
        int target=19;
        int lowerBound=lowerBound(arr,target);
        System.out.println("Lowerbound is:"+lowerBound);
    }
}
