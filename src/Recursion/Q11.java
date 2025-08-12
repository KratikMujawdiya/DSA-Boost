package Recursion;

public class Q11 {
    public static int binarySearch(int arr[],int target,int start,int end){
        //Base Case
        if(start>end){
            return -1;
        }
        //Work
        int mid=start+(end-start)/2;
        if(arr[mid]==target){
            return mid;
        }
        //Recursive calls
        if(arr[mid]>target){
            //left search
            return binarySearch(arr,target,start,mid-1);
        }else{
            //right search
            return binarySearch(arr,target,mid+1,end);
        }
    }
    public static void main(String[] args) {
        int arr[]={15,15,35,45,55,65,75,85,95};
        int target=95;
        int start=0;
        int end=arr.length-1;
        int ans=binarySearch(arr,target,start,end);
        System.out.println(ans);
    }
}
