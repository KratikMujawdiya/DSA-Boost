package ArrayList;

import java.util.ArrayList;

public class Q8 {
    public static boolean pairSum(ArrayList<Integer>list,int target){

        //----------------->Brute force approach

        /* for(int i=0; i<list.size(); i++){
            for(int j=i+1; j<list.size(); j++){
                if(list.get(i)+list.get(j)==target){
                   return true;
                }
            }
        }
        return false;*/

        //Time Complexity:O(N2)
        //Space Complexity:O(1)

        //--------------->Optimized way

        //Array is sorted so we can use two pointer

        int lp=0,rp=list.size()-1;
        while (lp<rp){
            if(list.get(lp)+list.get(rp)==target){
                return true;
            }
            else if(list.get(lp)+list.get(rp)<target){
                lp++;
            }
            else{
                rp--;
            }
        }
        return false;

        //Time Complexity:O(N)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        ArrayList<Integer>list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        int target=5;
        boolean ans=pairSum(list,target);
        if(ans){
            System.out.println("Pair exist");
        }else{
            System.out.println("Pair not exist");
        }
    }
}
