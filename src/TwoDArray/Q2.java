package TwoDArray;

import java.util.Scanner;

public class Q2 {
    public static void printRowWise(int nums[][]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter inputs row wise:-");
        for(int i=0; i<nums.length; i++){
            for(int j=0; j<nums.length; j++){
                nums[i][j]=sc.nextInt();//Space ke sath input leta hai and line ke sath bhi
            }
        }
        for(int i=0; i<nums.length; i++){
            for(int j=0; j<nums.length; j++){
                System.out.print(nums[i][j]+" ");
            }
            System.out.println();
        }
        //Time Complexity:O(N2)
        //Space Complexity:O(1)
    }
    public static void printColumnWise(int nums[][]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter inputs column wise:-");
        for(int i=0; i<nums.length; i++){
            for(int j=0; j<nums.length; j++){
                nums[j][i]=sc.nextInt();//Space ke sath input leta hai and line ke sath bhi
            }
        }
        for(int i=0; i<nums.length; i++){
            for(int j=0; j<nums.length; j++){
                System.out.print(nums[i][j]+" ");
            }
            System.out.println();
        }
        //Time Complexity:O(N2)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of rows:");
        int rowLength=sc.nextInt();
        System.out.println("Enter the number of columns:");
        int colLength=sc.nextInt();
        int arr[][]=new int[rowLength][colLength];
        printRowWise(arr);
        printColumnWise(arr);
    }
}
