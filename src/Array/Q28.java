package Array;

public class Q28 {
    public static int maxProduct(int[] nums) {
        if(nums.length==1){
            return nums[0];
        }
        int maxProduct=0;
        for(int i=0; i<nums.length; i++){
            int currProduct=1;
            for(int j=i; j<nums.length; j++){
                currProduct=currProduct*nums[j];
                maxProduct=Math.max(currProduct,maxProduct);
            }
        }
        return maxProduct;
        //Time Complexity:O(N2)
        //Space Complexity:o(1)
    }
    public static void main(String[] args) {
      int nums[]={2,3,-2,4};
      int ans=maxProduct(nums);
        System.out.println(ans);
    }
}
