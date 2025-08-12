package BitManipulation;

public class Q6 {
    public static int clearIthBit(int n,int i){
         int bitMask=~(1<<i);
         int result=n&bitMask;
         return result;
    }
    public static void main(String[] args) {
        int n=10,i=1;//1010=1000=8
        int ans=clearIthBit(n,i);
        System.out.println(ans);
    }
}
