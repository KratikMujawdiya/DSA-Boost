package Recursion;

public class Q2 {
    public static void print(int n){
        //Base Case
        if(n==0){
           return;
        }
        //Recursive call
        print(n-1);
        //work
        System.out.print(n+" ");
    }
    public static void main(String[] args) {
        int n=5;
        print(n);
    }
}
