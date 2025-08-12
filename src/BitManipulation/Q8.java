package BitManipulation;

import java.util.Scanner;

public class Q8 {
    public static boolean isEven(int n){
        int bitMask=1;
        if((n&bitMask)==0){
            return true;
        }else{
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();
        boolean ans=isEven(n);
        if(ans){
            System.out.println("Even Number");
        }else{
            System.out.println("Odd Number");
        }
    }
}
