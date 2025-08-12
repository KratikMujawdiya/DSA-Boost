package Array;

public class Q16 {
    public static int findMaxConsecutiveOnes(int[] nums) {
        int count=0,ans=0;
        for(int i=0; i<nums.length; i++){
            if(nums[i]==1){
                count++;
            }else{
                count=0;
            }
            ans=Math.max(ans,count);
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[]={1,1,0,1,1,1};
        int ans=findMaxConsecutiveOnes(arr);
        System.out.println(ans);
    }
}
