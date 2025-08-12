package Recursion;

public class Q5 {
    public static void printDigit(int n){
        //Base Case
        if(n==0){
            return;
        }
        //work
        System.out.println(n%10);
        //Recursive call
        printDigit(n/10);
    }
    public static void main(String[] args) {
        int n=6478;
        printDigit(n);
    }
}
