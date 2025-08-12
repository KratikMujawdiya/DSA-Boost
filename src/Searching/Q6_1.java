package Searching;

public class Q6_1 {
    public static int findFloor(int arr[],int x){
        //Array is sorted so:-
        for(int i=arr.length-1; i>=0; i--){
            if(arr[i]<=x){
                return arr[i];
            }
        }
        return -1;
    }
    public static int findCeil(int arr[],int x){
        for(int i=0; i<arr.length; i++){
            if(arr[i]>=x){
                return arr[i];
            }
        }
        return -1;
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
