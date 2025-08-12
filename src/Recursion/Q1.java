package Recursion;

public class Q1 {
    public static void print(int n){
        //Base Case
        if(n==0){
            return;
        }
        //Work
        System.out.println("Hello World");
        //Recursive calls
        print(n-1);
    }
    public static void main(String[] args) {
        int n=5;
        print(n);
    }
}
