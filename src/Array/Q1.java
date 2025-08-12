package Array;

import java.util.Scanner;

public class Q1 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n=sc.nextInt();

        //Create Array
        int arr[]=new int[n];

        //Taken input from user
        System.out.println("Enter the elements of an array:");
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }

        //sum && avg
        int sum=0;
        for(int i=0; i<n; i++){
            sum=sum+arr[i];
        }
        double avg=(double) sum/n;
        System.out.println("Sum of elements of an array is:"+sum);
        System.out.println("Average of elements of an array is:"+avg);
    }
}
