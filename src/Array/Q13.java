package Array;

import java.util.Arrays;
import java.util.HashSet;

public class Q13 {
    public static int[] removeDuplicates(int arr[]){

        //------------>Brute force approach

        /* HashSet<Integer>set=new HashSet<>();
        for(int i=0; i<arr.length; i++){
            set.add(arr[i]);
        }
        int j=0;
        for(int i:set){
          arr[j++]=i;
        }
        return arr; */

        //Time complexity: O(n*log(n))+O(n)//Because inserting element in set takes log n time
        //Space Complexity: O(n)

       //--------------------->Optimized approach

        int i = 0;
        for (int j = 1; j < arr.length; j++) {
            if (arr[i] != arr[j]) {
                i++;
                arr[i] = arr[j];
            }
        }
        return arr;

        //Time Complexity=O(n)
        //Space Complexity=O(1)
    }
    public static void main(String[] args) {
        int arr[]={1,1,2,2,2,3,3};
        int ans[]=removeDuplicates(arr);
        System.out.println(Arrays.toString(ans));
    }
}
