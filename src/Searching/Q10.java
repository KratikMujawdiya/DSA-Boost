package Searching;

public class Q10 {
    public static int singleNonDuplicate(int nums[]){

        //------------>Brute force approach

        /* int count;
        for(int i=0; i<nums.length; i++){
            count=0;
            for(int j=0; j<nums.length; j++){
                if(nums[i]==nums[j]){
                    count++;
                }
            }
            if(count==1){
                return nums[i];
            }
        }
        return -1;*/

        //Time complexity:O(N2)
        //Space complexity:O(1)

        //---------------->Better approach

        /* int ans=0;
        for(int i=0; i<nums.length; i++){
            ans=ans^nums[i];
        }
        return ans;*/

        //Time Complexity:O(N)
        //Space Complexity:O(1)

        //-------------->Optimized approach

        int s=0;
        int e=nums.length-1;

        while (s<=e){
           int mid=s+(e-s)/2;
           if(s==e){//single element or only 1 length ke case me
              return nums[s];
           }
           //mid->even
           if(mid%2==0){
               if(nums[mid]==nums[mid+1]){
                   //left side khada hu, so ans right side hoga then
                   s=mid+2;
               }else{
                   //mid can be ans and right side khada hu then
                   e=mid;
               }
           }else{//mid->odd
               if(nums[mid]==nums[mid-1]){
                   //left side khada hu and mid can not be ans because ans on even not on odd position
                   s=mid+1;
               }else{
                   e=mid-1;
               }
           }
        }
        return -1;
    }
    public static void main(String[] args) {
        int nums[]={1,1,2,3,3,4,4,8,8};
        int ans=singleNonDuplicate(nums);
        System.out.println(ans);
    }
}
