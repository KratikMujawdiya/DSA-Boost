package Stack;

import java.util.Arrays;
import java.util.Stack;
public class Q10_2 {
    public static int[] nextGreater(int arr[]){
        Stack<Integer>s=new Stack<>();
        int nge[]=new int[arr.length];
        for(int i=arr.length-1; i>=0; i--){
            while (!s.isEmpty() && arr[s.peek()]>=arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nge[i]=-1;
            }else {
                nge[i]=arr[s.peek()];
            }
            s.push(i);
        }
        return nge;
        //Time Complexity:O(N)
        //Space Complexity:O(N)
    }
    public static void main(String args[]){
        int arr[]={6,8,0,1,3};
        int ans[]=nextGreater(arr);
        System.out.println(Arrays.toString(ans));
    }
}
