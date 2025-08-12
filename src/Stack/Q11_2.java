package Stack;
import java.util.Arrays;
import java.util.Stack;
public class Q11_2 {
    public static int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        Stack<Integer>s=new Stack<>();
        int nge[]=new int[nums.length];
        for(int i=2*n-1; i>=0; i--){
            while(!s.isEmpty() && nums[s.peek()]<=nums[i%n]){
                s.pop();
            }
            if(s.isEmpty()){
                nge[i%n]=-1;
            }else{
                nge[i%n]=nums[s.peek()];
            }
            s.push(i%n);
        }
        return nge;
    }
    public static void main(String[] args) {
       int arr[]={1,2,3,4,3};
       int ans[]=nextGreaterElements(arr);
        System.out.println(Arrays.toString(ans));
    }
}
