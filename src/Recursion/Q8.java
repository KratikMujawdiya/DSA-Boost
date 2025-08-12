package Recursion;

public class Q8 {
    public static int findHCF(int n1,int n2){
        if(n1==n2){
            return n1;
        }else if(n1==0){
            return n2;
        }else if(n2==0){
            return n1;
        }

        if(n1>n2){
            return findHCF(n1%n2,n2);
        }else{
            return findHCF(n1,n2%n1);
        }
    }
    public static void main(String[] args) {
        int n1=12,n2=16;
        int ans=findHCF(n1,n2);
        System.out.println(ans);
    }
}
