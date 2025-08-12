package Recursion;

public class Q3 {
    public static void print(int n){
        //Base Case
        if(n==0){
            return;
        }
        //work
        System.out.print(n+" ");
        //Recursive call
        print(n-1);
    }
    public static void main(String[] args) {
        int n=10;
        print(n);
    }
}
