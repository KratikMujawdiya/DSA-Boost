package Stack;

import java.util.Arrays;
import java.util.Stack;

public class Q18 {
    public static int[] asteroidCollision(int asteroids[]){
        Stack<Integer>s=new Stack<>();
        for(int i=0; i<asteroids.length; i++){
            if(asteroids[i]>0){
                s.push(asteroids[i]);
            }else{
                while (!s.isEmpty() && s.peek()>0 && s.peek()<Math.abs(asteroids[i])){
                    s.pop();
                }
                if(!s.isEmpty() && s.peek()==Math.abs(asteroids[i])){
                    s.pop();
                }
                else if(s.isEmpty() || s.peek()<0){
                    s.push(asteroids[i]);
                }
            }
        }
        int arr[]=new int[s.size()];
        for(int i=arr.length-1; i>=0; i--){
            arr[i]=s.pop();
        }
        return arr;
        //Time Complexity: O(N)
       // Space Complexity: O(N)
    }
    public static void main(String[] args) {
        int asteroids[]={4,7,1,1,2,-3,-7,17,15,-18,-19};
        int ans[]=asteroidCollision(asteroids);
        System.out.println(Arrays.toString(ans));
    }
}
