package Backtracking;

import java.util.Arrays;

public class Q1 {
    public static void printArr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void changeArr(int arr[],int i,int val){
       //Base Case
       if(i==arr.length){
           System.out.println("Before Backtracking:");
           printArr(arr);
           return;
       }
      //work
      arr[i]=val;
      //Recursive call
       changeArr(arr,i+1,val+1);
       //Backtracking
        arr[i]=arr[i]-2;

        //Time Complexity:O(N)
        //Space Complexity=stack space=O(N)
    }
    public static void main(String[] args) {
        int arr[]=new int[5];
        changeArr(arr,0,1);
        System.out.println("After Backtracking:");
        printArr(arr);
    }
}
