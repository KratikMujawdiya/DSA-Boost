package Array;

public class Q26 {
    public static int maxProduct(int[] nums) {
        //--------->Brute force approach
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
    }
    public static void main(String[] args) {
        int arr[]={2,3,-2,4};
        int ans=maxProduct(arr);
        System.out.println(ans);
    }
}
