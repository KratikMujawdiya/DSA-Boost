package BitManipulation;

import java.util.Scanner;

public class Q9 {
    public static int countSetBits(int n){
         int count=0;
         int bitMask=1;
         while(n>0){
            if((n&bitMask)==1){//OR->(n&bitMask)!=0
                count++;
            }
            n=n>>1;
         }
         return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();
        int ans=countSetBits(n);
        System.out.println(ans);
    }
}
