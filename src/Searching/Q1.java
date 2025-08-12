package Searching;

public class Q1 {
    public static int linearSearch(int arr[],int key){
       for(int i=0; i<arr.length; i++){
           if(arr[i]==key){
               return i;
           }
       }
       return -1;
       //Time Complexity:O(N)
       //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10,12,14,16};
        int key=16;
        int ans=linearSearch(arr,key);
        System.out.println(key+" found at index:"+ans);
    }
}
