package Stack;

import java.util.Arrays;

public class Q10_1 {
    public static int[] nextSmallest(int arr[]){
        int nge[]=new int[arr.length];
        Arrays.fill(nge,-1);
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[j]<arr[i]){
                    nge[i]=arr[j];
                    break;
                }
            }
        }
        return nge;
        //Time Complexity:O(N2)
        // Space Complexity:O(N)
    }
    public static void main(String[] args) {
        int arr[]={6,8,0,1,3};
        int ans[]=nextSmallest(arr);
        System.out.println(Arrays.toString(ans));
    }
}
