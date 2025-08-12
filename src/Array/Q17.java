package Array;

import java.util.Arrays;

public class Q17 {
    public static int[] moveZeroesEnd(int nums[]){

        //--------------->Brute force approach

        /* ArrayList<Integer>list=new ArrayList<>();
        for(int i=0; i<nums.length; i++){
            if(nums[i]!=0){
                list.add(nums[i]);
            }
        }
        for(int i=0; i<list.size(); i++){
            nums[i]=list.get(i);
        }
        for(int i=list.size(); i<nums.length; i++){
            nums[i]=0;
        }
        return nums;*/

        //Time Complexity=O(n)+O(x)+O(n-x)=O(n)
        //Space Complexity=O(n)

        //------------->Optimized approach

        int j=0;
        for(int i=0; i<nums.length; i++){
            if(nums[i]!=0){
                nums[j]=nums[i];
                j++;
            }
        }
        for(int i=j; i<nums.length; i++){
            nums[i]=0;
        }
        return nums;

        //Time Complexity=O(n)+o(n-x)=O(n)
        //Space Complexity=O(1)
    }
    public static void main(String[] args) {
       int nums[] = {0,1,0,3,12};//Output: [1,3,12,0,0]
       int ans[]=moveZeroesEnd(nums);
        System.out.println(Arrays.toString(ans));
    }
}
