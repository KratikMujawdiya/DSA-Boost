package ArrayList;

import java.util.ArrayList;

public class Q9 {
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

        int pivot=-1;
        for(int i=0; i<list.size()-1; i++){
            if(list.get(i)>list.get(i+1)){
                pivot=i;
                break;
            }
        }

        int lp=pivot+1,rp=pivot;

        while (lp!=rp){
            if(list.get(lp)+list.get(rp)==target){
                return true;
            }
            else if(list.get(lp)+list.get(rp)<target){
                lp=(lp+1)%list.size();
            }
            else{
                rp=(list.size()+rp-1)%list.size();
            }
        }
        return false;

        //Time Complexity:O(N)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        ArrayList<Integer>list=new ArrayList<>();
        int target=16;
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);
        boolean ans=pairSum(list,target);
        if(ans){
            System.out.println("Pair exist");
        }else{
            System.out.println("Pair not exist");
        }
    }
}
