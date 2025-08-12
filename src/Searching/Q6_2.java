package Searching;

public class Q6_2 {
    public static int findFloor(int arr[],int x){
        int s=0,e=arr.length-1;
        int ans=-1;
        while (s<=e){
            int mid=s+(e-s)/2;
            if(arr[mid]<=x){
                ans=arr[mid];
                //search for largest element
                s=mid+1;
            }else{
                e=mid-1;
            }
        }
        return ans;
    }
    public static int findCeil(int arr[],int x){
        int s=0,e=arr.length-1;
        int ans=-1;
        while (s<=e){
            int mid=s+(e-s)/2;
            if(arr[mid]>=x){
                ans=arr[mid];
                //search for smallest element
                e=mid-1;
            }else{
                s=mid+1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[] ={3, 4, 4, 7, 8, 10}, x= 5;
        int floor=findFloor(arr,x);
        //floor: floor of x is the largest element in the array which is smaller than or equal to x.
        //floor:arr[mid]<=x
        int ceil=findCeil(arr,x);
        //ceil:ceiling of x is the smallest element in the array greater than or equal to x.
        //ceil:arr[mid]>=x
        System.out.println(floor+" "+ceil);
    }
}
