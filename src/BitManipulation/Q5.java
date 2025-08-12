package BitManipulation;

public class Q5 {
    public static int setIthBit(int n,int i){
        int bitMask=1<<i;
        int result=n|bitMask;
        return result;
    }
    public static void main(String[] args) {
       int n=10,i=2;
       int ans=setIthBit(n,i);
       System.out.println(ans);
    }
}
