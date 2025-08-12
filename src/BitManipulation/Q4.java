package BitManipulation;

public class Q4 {
    public static int getIthBit(int n,int i){
        int bitMask=1<<i;
        if((n&bitMask)==0){
            return 0;
        }else{
            return 1;
        }
    }
    public static void main(String args[]){
        int n=10,i=2;
        int ans=getIthBit(n,i);
        System.out.println(ans);
    }
}
