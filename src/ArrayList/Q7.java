package ArrayList;

import java.util.ArrayList;

public class Q7 {
    public static int maxWater(ArrayList<Integer>height){

        //------------>Brute force approach

        /* int maxWater=0;
           for(int i=0; i<height.size(); i++){
                for(int j=i+1; j<height.size(); j++){
                    int ht=Math.min(height.get(i),height.get(j));
                    int width=j-i;
                    int currWater=ht*width;
                    maxWater=Math.max(maxWater,currWater);
                }
           }
        return maxWater;*/

        //Time Complexity:O(N2)
        //Space Complexity:O(1)

       //------------->Optimized way

       int lp=0,rp=height.size()-1,maxWater=0;
       while (lp<rp){
           int hight=Math.min(height.get(lp),height.get(rp));
           int width=rp-lp;
           int currWater=hight*width;
           maxWater=Math.max(maxWater,currWater);

           //Update pointer

           if(height.get(lp)<height.get(rp)){
               lp++;
           }else{
               rp--;
           }
       }
       return maxWater;

        //Time Complexity:O(N)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        ArrayList<Integer>list=new ArrayList<>();
        list.add(1);
        list.add(8);
        list.add(6);
        list.add(2);
        list.add(5);
        list.add(4);
        list.add(8);
        list.add(3);
        list.add(7);
        int ans=maxWater(list);
        System.out.println(ans);
    }
}
