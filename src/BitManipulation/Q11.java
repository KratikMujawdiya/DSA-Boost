package BitManipulation;

public class Q11 {
    public static int minBitFlips(int start,int goal){
        int ans=start^goal;
        int bitMask=1;
        int count=0;
        while(ans>0){
            if((ans&bitMask)==1){
                count++;
            }
            ans=ans>>1;
        }
        return count;
    }
    public static void main(String[] args) {
        int start=10,goal=7;
        int answer=minBitFlips(start,goal);
        System.out.println(answer);
    }
}
