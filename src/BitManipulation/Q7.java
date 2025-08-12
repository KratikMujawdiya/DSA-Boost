package BitManipulation;

public class Q7 {
    public static int setIthBit(int n,int i){
        int bitMask=1<<i;
        return n|bitMask;
    }
    public static int clearIthBit(int n,int i){
        int bitMask=~(1<<i);
        return n&bitMask;
    }
    public static int updateIthBit(int n,int i){
        int getBit=n&(1<<i);
        if(getBit==0){
             return setIthBit(n,i);
        }else{
            return clearIthBit(n,i);
        }
    }
    public static void main(String[] args) {
        int n=10,i=2;
        int ans=updateIthBit(n,i);
        System.out.println(ans);
    }
}
