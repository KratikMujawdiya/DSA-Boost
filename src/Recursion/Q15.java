package Recursion;

public class Q15 {
    public static void printAllBinaryString(int n,int lastPlace,String ans){
        //Base case
        if(n==0){
            System.out.println(ans);
            return;
        }
        //work+recursive call
        printAllBinaryString(n-1,0,ans+"0");

        if(lastPlace==0){
            printAllBinaryString(n-1,1,ans+"1");
        }
    }
    public static void main(String[] args) {
        printAllBinaryString(3,0," ");
    }
}
